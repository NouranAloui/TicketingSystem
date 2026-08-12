package com.example.ticketing.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ByCounterSummaryDTO {
    private Integer counterId;
    private String name;
    private Long totalTickets;
    private Double avgServiceSeconds;
}
