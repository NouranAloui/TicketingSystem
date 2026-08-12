package com.example.ticketing.service;

import com.example.ticketing.dto.dashboard.FeedbackSummaryDTO;
import com.example.ticketing.dto.dashboard.PerFeedbackSummary;
import com.example.ticketing.dto.feedback.FeedbackDto;
import com.example.ticketing.entities.CustomerFeedback;
import com.example.ticketing.entities.Ticket;
import com.example.ticketing.enums.TicketStatus;
import com.example.ticketing.exceptions.BadRequestException;
import com.example.ticketing.exceptions.ConflictException;
import com.example.ticketing.exceptions.ResourceNotFoundException;
import com.example.ticketing.exceptions.UnprocessableContent;
import com.example.ticketing.repository.CustomerFeedbackRepository;
import com.example.ticketing.repository.TicketRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerFeedbackService {
    private final CustomerFeedbackRepository customerFeedbackRepository;
    private final TicketRepository ticketRepository;


    public @Nullable FeedbackSummaryDTO getFeedbackSummary() {
        FeedbackSummaryDTO feedbackSummaryDTO = new FeedbackSummaryDTO(new ArrayList<>(),0.00);
        feedbackSummaryDTO.setAverageRating(customerFeedbackRepository.getAvgRating());
        List<PerFeedbackSummary> feedbacks = customerFeedbackRepository.findAll()
                .stream()
                .map(customerFeedback -> new PerFeedbackSummary(
                        customerFeedback.getId(),
                        customerFeedback.getRating(),
                        customerFeedback.getComment()
                ))
                .toList();

        feedbackSummaryDTO.getPerFeedbackSummaryList().addAll(feedbacks);
        return feedbackSummaryDTO;
    }


    public void createFeedback(FeedbackDto customerFeedback) {
        Ticket ticket = ticketRepository.findById(customerFeedback.getTicketId())
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));

        if (ticket.getStatus() != TicketStatus.COMPLETED) {
            throw new UnprocessableContent("Ticket not yet COMPLETED");
        }
        if (customerFeedbackRepository.existsByTicketId(customerFeedback.getTicketId())) {
            throw new ConflictException("Feedback already exists for this ticket");
        }
        if (customerFeedback.getRating() < 1 || customerFeedback.getRating() > 5) {
            throw new BadRequestException("Rating must be between 1 and 5");
        }

        CustomerFeedback feedback = new CustomerFeedback();
        feedback.setTicket(ticket);
        feedback.setRating(customerFeedback.getRating());
        feedback.setComment(customerFeedback.getComment());
        customerFeedbackRepository.save(feedback);
    }
}
