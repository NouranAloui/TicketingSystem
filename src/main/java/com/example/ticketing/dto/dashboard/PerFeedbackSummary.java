package com.example.ticketing.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PerFeedbackSummary {
    private Integer id;
    private Integer rating;
    private String comment;
}
