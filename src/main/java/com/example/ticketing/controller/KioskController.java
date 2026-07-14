package com.example.ticketing.controller;

import com.example.ticketing.dto.kiosk.CreateTicketRequest;
import com.example.ticketing.dto.kiosk.TicketDTO;
import com.example.ticketing.entities.ServiceEntity;
import com.example.ticketing.entities.Ticket;
import com.example.ticketing.enums.TicketStatus;
import com.example.ticketing.service.ServiceService;
import com.example.ticketing.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/kiosk")
public class KioskController {
    private final ServiceService serviceService;
    private final TicketService ticketService;

//    GET/api/tickets/{id}/status
    @GetMapping("/services")
    public Optional<List<ServiceEntity>> getServices() {
        return serviceService.getServices();
    }

    @PostMapping("/tickets")
    public ResponseEntity<TicketDTO> createTicket(@Valid @RequestBody CreateTicketRequest request) {
        TicketDTO ticket = ticketService.createTicket(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
    }

    @GetMapping("/tickets/{id}/status")
    public ResponseEntity<TicketStatus> getTicketStatus(@PathVariable Long id) {
        TicketStatus status = ticketService.getTicketStatus(id.intValue());
        return ResponseEntity.ok(status);
    }

}
