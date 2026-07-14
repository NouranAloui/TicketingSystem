package com.example.ticketing.controller;

import com.example.ticketing.enums.TicketStatus;
import com.example.ticketing.service.TicketService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService ticketService;
    //    POST /api/tickets/{id}/start-serving
//    POST /api/tickets/{id}/complete
//    POST /api/tickets/{id}/hold
//    POST /api/tickets/{id}/resume
//    POST /api/tickets/{id}/transfer
//    POST /api/tickets/{id}/cancel

    @PostMapping("/{id}/start-serving")
    public ResponseEntity<String> ticketStartServing(@PathVariable Integer id){
        ticketService.updateTicketStatus(id, TicketStatus.SERVING);
        return ResponseEntity.ok("Ticket started serving");
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<String> ticketComplete(@PathVariable Integer id){
        ticketService.updateTicketStatus(id, TicketStatus.COMPLETED);
        return ResponseEntity.ok("Ticket completed");
    }

    @PostMapping("/{id}/hold")
    public ResponseEntity<String> ticketHold(@PathVariable Integer id){
        ticketService.updateTicketStatus(id, TicketStatus.ON_HOLD);
        return ResponseEntity.ok("Ticket hold");
    }

    @PostMapping("/{id}/resume")
    public ResponseEntity<String> ticketResume(@PathVariable Integer id){
        ticketService.updateTicketStatus(id, TicketStatus.SERVING);
        return ResponseEntity.ok("Ticket resumed");
    }

    @PostMapping("/{id}/transfer")
    public ResponseEntity<String> ticketTransfer(@PathVariable Integer id){
        ticketService.updateTicketStatus(id, TicketStatus.WAITING);
        return ResponseEntity.ok("Ticket transferred");
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<String> ticketCancel(@PathVariable Integer id){
        ticketService.updateTicketStatus(id, TicketStatus.CANCELLED);
        return ResponseEntity.ok("Ticket cancelled");
    }

}
