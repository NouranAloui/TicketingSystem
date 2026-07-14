package com.example.ticketing.controller;

import com.example.ticketing.dto.lcd.TicketToDisplay;
import com.example.ticketing.service.TicketService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/display")
public class LcdController {

    private final TicketService ticketService;

    @GetMapping("/now-serving")
    public ResponseEntity<List<TicketToDisplay>> getDisplay() {
        //get all tickets with Called or serving status
        List<TicketToDisplay> ticketToDisplay = ticketService.getDisplay();
        return ResponseEntity.ok(ticketToDisplay);
    }
}
