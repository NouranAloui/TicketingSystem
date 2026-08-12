package com.example.ticketing.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeedbackSummaryDTO {
    private List<PerFeedbackSummary> perFeedbackSummaryList;
    private Double averageRating;
}
