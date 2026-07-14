package com.example.ticketing.service;

import com.example.ticketing.entities.Ticket;
import com.example.ticketing.entities.TicketEvent;
import com.example.ticketing.enums.TicketEventType;
import com.example.ticketing.enums.TicketStatus;
import com.example.ticketing.repository.TicketEventRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class TicketEventService {
    private final TicketEventRepository ticketEventRepository;

    public void createTicketEvent(Ticket oldestTicket, TicketEventType ticketStatus,
                                  Integer counterId) {
        TicketEvent ticketEvent = new TicketEvent();
        ticketEvent.setTicketId(oldestTicket.getId());
        ticketEvent.setEventType(ticketStatus);
        ticketEvent.setCounterId(counterId);

        ticketEventRepository.save(ticketEvent);
    }
    public void createTicketStatusEvent(Integer id, TicketEventType ticketStatus) {
        ticketEventRepository.save(TicketEvent.builder()
                .ticketId(id)
                .eventType(ticketStatus)
                .build());
    }
}
