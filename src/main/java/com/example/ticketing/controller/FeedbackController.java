package com.example.ticketing.controller;

import com.example.ticketing.dto.feedback.FeedbackDto;
import com.example.ticketing.entities.CustomerFeedback;
import com.example.ticketing.service.CustomerFeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/feedback")
@RequiredArgsConstructor
public class FeedbackController {
    private final CustomerFeedbackService customerFeedbackService;

    @PostMapping
    public ResponseEntity<String> createFeedback(@RequestBody FeedbackDto customerFeedback) {
        customerFeedbackService.createFeedback(customerFeedback);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Feedback created successfully");
    }
}
