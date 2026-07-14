package com.example.ticketing.service;

import com.example.ticketing.dto.kiosk.CreateTicketRequest;
import com.example.ticketing.dto.kiosk.TicketDTO;
import com.example.ticketing.dto.lcd.TicketToDisplay;
import com.example.ticketing.entities.ServiceEntity;
import com.example.ticketing.entities.Ticket;
import com.example.ticketing.entities.TicketEvent;
import com.example.ticketing.enums.TicketEventType;
import com.example.ticketing.enums.TicketStatus;
import com.example.ticketing.exceptions.BusinessRuleViolationException;
import com.example.ticketing.exceptions.ResourceNotFoundException;
import com.example.ticketing.repository.ServiceRepository;
import com.example.ticketing.repository.TicketEventRepository;
import com.example.ticketing.repository.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Service
@AllArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepository;
    private final ServiceRepository serviceRepository;
    private final TicketEventRepository ticketEventRepository;
    private final SmsService smsService;
    private final TicketEventService ticketEventService;


    @Transactional
    public TicketDTO createTicket(CreateTicketRequest request) {

        ServiceEntity service = serviceRepository.findById(Long.valueOf(request.getServiceId()))
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Service " + request.getServiceId() + " not found"));

        if (!service.getIsActive()) {
            throw new BusinessRuleViolationException(
                    "Service '" + service.getNameEn() + "' is not currently active");
        }

        Ticket ticket = Ticket.builder()
                .ticketNumber(generateTicketNumber(service))
                .service(service)
                .phoneNumber(request.getPhoneNumber())
                .status(TicketStatus.WAITING)
                .build();
        ticket = ticketRepository.save(ticket);

        ticketEventRepository.save(TicketEvent.builder()
                        .ticketId(ticket.getId())
                        .eventType(TicketEventType.CREATED)
                .build());

        String smsStatus;
        try {
            smsStatus = smsService.sendSms(request.getPhoneNumber(),
                    "Your ticket has been created. Ticket Number: " + ticket.getTicketNumber() +
                            "\nCount of people ahead in queue: " + countAhead(ticket));
        } catch (Exception ex) {
            log.warn("SMS send failed for ticket {}: {}", ticket.getTicketNumber(), ex.getMessage());
            smsStatus = "FAILED";
        }

        return new TicketDTO(
                ticket.getId(), ticket.getTicketNumber(), service.getId(),
                ticket.getStatus(), ticket.getCreatedAt(), countAhead(ticket), smsStatus);
    }

    private String generateTicketNumber(ServiceEntity service) {
        long countToday = ticketRepository.countByServiceIdAndCreatedAtAfter(
                Long.valueOf(service.getId()), LocalDate.now().atStartOfDay());
        //pad zeros up to 3 digits — force Locale.ENGLISH so digits are always 0-9,
        //regardless of the server/OS default locale (which may be Arabic)
        return service.getSymbol() + "-" + String.format(Locale.ENGLISH, "%03d", countToday + 1);
    }

    private int countAhead(Ticket ticket) {
        return (int) ticketRepository.countByServiceIdAndStatusAndCreatedAtBefore(
                Long.valueOf(ticket.getService().getId()), TicketStatus.WAITING, ticket.getCreatedAt());
    }

    public TicketStatus getTicketStatus(Integer id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
        return ticket.getStatus();
    }

    public Optional<Ticket> getInProgressTicketByCounter(Integer counterId) {
        return ticketRepository.findByCounterIdAndStatus(counterId, TicketStatus.SERVING);
    }

    public Ticket getOldestWaitingTicketForService(Integer service) {
        Optional<Ticket> ticketOpt = ticketRepository.findFirstByService_IdAndStatusOrderByCreatedAtAsc(
                service, TicketStatus.WAITING);
        // Return null if no waiting tickets are found for the service
        return ticketOpt.orElse(null);
    }

    public void updateTicket(Ticket oldestTicket) {
        ticketRepository.save(oldestTicket);
    }

    public void calledToServing(Integer id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
        if (ticket.getStatus() != TicketStatus.CALLED && ticket.getStatus() != TicketStatus.ON_HOLD)
            throw new BusinessRuleViolationException("Ticket is not called nor held can not be " +
                    "serving");
        ticket.setStatus(TicketStatus.SERVING);
        ticket.setServingAt(LocalDateTime.now());
        ticketRepository.save(ticket);
    }
    private void servingToCompleted(Integer id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
        if (ticket.getStatus() != TicketStatus.SERVING)
            throw new BusinessRuleViolationException("Ticket is not serving can not be completed");
        ticket.setStatus(TicketStatus.COMPLETED);
        ticket.setCompletedAt(LocalDateTime.now());
        ticketRepository.save(ticket);
    }
    private void servingToOnHold(Integer id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
        if (ticket.getStatus() != TicketStatus.SERVING)
            throw new BusinessRuleViolationException("Ticket is not serving can not be on hold");
        ticket.setStatus(TicketStatus.ON_HOLD);
        ticketRepository.save(ticket);
    }
    private void toWaiting(Integer id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
        if (ticket.getStatus() == TicketStatus.CANCELLED || ticket.getStatus() == TicketStatus.COMPLETED)
            throw new BusinessRuleViolationException("Ticket is already canceled or completed can" +
                    " not be waiting");
        ticket.setStatus(TicketStatus.WAITING);
        ticketRepository.save(ticket);
    }
    private void toCanceled(Integer id){
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
        if (ticket.getStatus() == TicketStatus.CANCELLED || ticket.getStatus() == TicketStatus.COMPLETED)
            throw new BusinessRuleViolationException("Ticket is already canceled or completed");
        ticket.setStatus(TicketStatus.CANCELLED);
        ticketRepository.save(ticket);
    }


    public void updateTicketStatus(Integer id, TicketStatus ticketStatus) {
        if(ticketStatus == TicketStatus.SERVING) {
            calledToServing(id);
            ticketEventService.createTicketStatusEvent(id,TicketEventType.SERVING);
            return;
        }
        if(ticketStatus == TicketStatus.COMPLETED) {
            servingToCompleted(id);
            ticketEventService.createTicketStatusEvent(id,TicketEventType.COMPLETED);
            return;
        }
        if (ticketStatus == TicketStatus.ON_HOLD)
        {
            servingToOnHold(id);
            ticketEventService.createTicketStatusEvent(id,TicketEventType.ON_HOLD);
            return;
        }
        if (ticketStatus == TicketStatus.WAITING)
        {
            toWaiting(id);
            ticketEventService.createTicketStatusEvent(id,TicketEventType.TRANSFERRED);
            return;
        }
        if (ticketStatus == TicketStatus.CANCELLED)
        {
            toCanceled(id);
            ticketEventService.createTicketStatusEvent(id,TicketEventType.CANCELLED);
            return;
        }
    }


    public List<TicketToDisplay> getDisplay() {
        List<Ticket> tickets = ticketRepository.findByStatusIn(List.of(TicketStatus.CALLED ,
                TicketStatus.SERVING));
        List<TicketToDisplay> ticketToDisplays = new ArrayList<>();
        for(Ticket ticket : tickets) {
            ticketToDisplays.add(new TicketToDisplay(ticket.getCounter().getName(),
                    ticket.getTicketNumber(), ticket.getService().getNameAr(),
                    ticket.getService().getNameEn(), ticket.getStatus().name()));
        }
        return ticketToDisplays;
    }
}