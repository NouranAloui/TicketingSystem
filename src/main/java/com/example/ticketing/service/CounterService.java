package com.example.ticketing.service;

import com.example.ticketing.auth.AuthRequest;
import com.example.ticketing.auth.AuthResponse;
import com.example.ticketing.auth.AuthService;
import com.example.ticketing.entities.Counter;
import com.example.ticketing.entities.CounterServiceEntity;
import com.example.ticketing.entities.Ticket;
import com.example.ticketing.enums.CounterStatus;
import com.example.ticketing.enums.TicketEventType;
import com.example.ticketing.enums.TicketStatus;
import com.example.ticketing.exceptions.ResourceNotFoundException;
import com.example.ticketing.repository.CounterRepository;
import com.example.ticketing.repository.CounterServiceEntityRepository;
import com.example.ticketing.repository.TicketEventRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CounterService {
    private final CounterRepository counterRepository;
    private final AuthService authService;
    private final TicketService ticketService;
    private final CounterServiceEntityRepository counterServiceRepository;
    private final TicketEventService ticketEventService;

    public Optional<AuthResponse> checkInCounter(Integer counterId, AuthRequest authRequest) {
        Counter counter = counterRepository.findById(counterId)
                .orElseThrow(() -> new ResourceNotFoundException("Counter not found."));

        if (counter.getStatus() != CounterStatus.CLOSED) {
            throw new ResourceNotFoundException("Counter is not available for check-in.");
        }
        //change counter status to OPEN
        counter.setStatus(CounterStatus.OPEN);
        counterRepository.save(counter);

        return Optional.ofNullable(authService.authenticate(authRequest));
    }


    public void checkOutCounter(Integer counterId) {
        Counter counter = counterRepository.findById(counterId)
                .orElseThrow(() -> new ResourceNotFoundException("Counter not found."));

        if (counter.getStatus() != CounterStatus.OPEN) {
            throw new ResourceNotFoundException("Counter is not available for check-out.");
        }
        //if there is any ticket in progress, throw exception
        if (ticketService.getInProgressTicketByCounter(counterId).isPresent()) {
            throw new ResourceNotFoundException("There is a ticket in progress. Cannot check out.");
        }
        counter.setStatus(CounterStatus.CLOSED);
        counterRepository.save(counter);
    }

    public Ticket callNextTicket(Integer counterId) {
        Counter counter = counterRepository.findById(counterId)
                .orElseThrow(() -> new ResourceNotFoundException("Counter not found."));

        //services of this counter
        List<CounterServiceEntity> services = counterServiceRepository.findByCounterId(counterId);
        if(services.isEmpty()) {
            throw new ResourceNotFoundException("No services assigned to this counter.");
        }
        var allTickets = new java.util.ArrayList<Ticket>();
        for (CounterServiceEntity service : services) {
            //for each service get the oldest waiting ticket
            Ticket ticket =
                    ticketService.getOldestWaitingTicketForService(service.getServiceId());
            if(ticket != null) {
                allTickets.add(ticket);
            }
        }
        //choose the oldest one
        Ticket oldestTicket = allTickets.stream()
                .min((t1, t2) -> t1.getCreatedAt().compareTo(t2.getCreatedAt()))
                .orElse(null);
        if(oldestTicket == null) {
            throw new ResourceNotFoundException("No waiting tickets available for this counter.");
        }
        //change ticket status to SERVING and assign counter
        oldestTicket.setStatus(TicketStatus.CALLED);
        oldestTicket.setCounter(counter);
        oldestTicket.setServingAt(java.time.LocalDateTime.now());
        ticketService.updateTicket(oldestTicket);

        //ADD TiecketEvent for CALLED
        ticketEventService.createTicketEvent(oldestTicket, TicketEventType.CALLED,counterId);

        return oldestTicket;
    }

}
