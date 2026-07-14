package com.example.ticketing.controller;

import com.example.ticketing.auth.AuthRequest;
import com.example.ticketing.auth.AuthResponse;
import com.example.ticketing.entities.Ticket;
import com.example.ticketing.service.CounterService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.json.HTTP;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/api/counter")
public class CounterController {
    private final CounterService counterService;

    @PostMapping("{counterId}/checkin")
    @Transactional
    public ResponseEntity<Optional<AuthResponse>> checkInCounter(@PathVariable Integer counterId,
                                                                @RequestBody AuthRequest authRequest) {
        Optional<AuthResponse> authResponse = counterService.checkInCounter(counterId, authRequest);
        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("{counterId}/checkout")
    @Transactional
    public ResponseEntity<String> checkOutCounter(@PathVariable Integer counterId) {
        counterService.checkOutCounter(counterId);
        return ResponseEntity.ok("Counter checked out successfully.");
    }

    @PostMapping("{counterId}/call-next")
    @Transactional
    public ResponseEntity<Ticket> callNextTicket(@PathVariable Integer counterId) {
        Ticket ticket = counterService.callNextTicket(counterId);
        return ResponseEntity.status(HttpStatus.OK).body(ticket);
    }

}
