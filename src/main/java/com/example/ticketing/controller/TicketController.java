package com.example.ticketing.controller;

import com.example.ticketing.dto.dashboard.TicketDetailDTO;
import com.example.ticketing.entities.Ticket;
import com.example.ticketing.enums.TicketStatus;
import com.example.ticketing.service.TicketService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@AllArgsConstructor
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService ticketService;

    @PostMapping("/{counterId}/{id}/call")
    public ResponseEntity<String> ticketCall(@PathVariable Integer counterId, @PathVariable Integer id){
        ticketService.setCounterId(counterId, id);
        ticketService.updateTicketStatus(id, TicketStatus.CALLED);
        return ResponseEntity.ok("Ticket called");
    }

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

//    GET /api/tickets?status=COMPLETED&serviceId=1&date=2026-07-27&page=0&size=20
//    Authorization: Bearer <manager's token>
//    return ticket list, each with its events

//    TicketController.search(...)     ← controller: reads @RequestParams, calls the service
//        │
//        ▼
//    TicketService.searchTickets(...)          ← service: builds the Specification, calls the repository
//        │
//        ▼
//    ticketRepository.findAll(spec, pageable)  ← repository: JpaSpecificationExecutor method, runs the query
    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public Page<TicketDetailDTO> search(
            @RequestParam(required = false) TicketStatus status,
            @RequestParam(required = false) Integer serviceId,
            @RequestParam(required = false) Integer counterId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {

        return ticketService.searchTickets(status, serviceId, counterId, date, pageable);
    }

}
