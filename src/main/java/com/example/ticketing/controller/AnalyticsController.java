package com.example.ticketing.controller;

import com.example.ticketing.dto.dashboard.ByCounterSummaryDTO;
import com.example.ticketing.dto.dashboard.ByServiceSummaryDTO;
import com.example.ticketing.dto.dashboard.FeedbackSummaryDTO;
import com.example.ticketing.dto.dashboard.SummaryDTO;
import com.example.ticketing.entities.CustomerFeedback;
import com.example.ticketing.service.CustomerFeedbackService;
import com.example.ticketing.service.TicketService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final TicketService ticketService;
    private final CustomerFeedbackService customerFeedbackService;
//    GET /api/analytics/summary
//
//    Query params: from, to (ISO dates) 200:
//
//    json
//    {
//        "totalTickets": 340,
//            "completed": 310,
//            "cancelled": 20,
//            "avgWaitingSeconds": 245,
//            "avgServiceSeconds": 180
//    }
//    GET /api/analytics/by-service
//
//    Breakdown per service: ticket count, avg waiting/service time. Good for "which service is the bottleneck."
//
//    GET /api/analytics/by-counter
//
//    Tickets served, avg service time, per counter/employee — basic staff performance view.
//
//    GET /api/analytics/feedback
//
//    Average rating, rating distribution (1–5 counts), recent comments.

    @GetMapping("/summary")
    public ResponseEntity<SummaryDTO> getSummary(@RequestParam(required = false) LocalDateTime from,
                                                 @RequestParam(required = false) LocalDateTime to) {
        return ResponseEntity.ok(ticketService.getSummary(from, to));
    }

    @GetMapping("/by-service")
    public ResponseEntity<List<ByServiceSummaryDTO>> getSummaryByService() {
        return ResponseEntity.ok(ticketService.getSummaryByService());
    }

    @GetMapping("/by-counter")
    public ResponseEntity<List<ByCounterSummaryDTO>> getSummaryByCounter() {
        return ResponseEntity.ok(ticketService.getSummaryByCounter());
    }

    @GetMapping("/feedback")
    public ResponseEntity<FeedbackSummaryDTO> getFeedback() {
        return ResponseEntity.ok(customerFeedbackService.getFeedbackSummary());
    }



}
