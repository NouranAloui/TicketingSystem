package com.example.ticketing.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SummaryDTO {

    private Long totalTickets;
    private Long completed;
    private Long cancelled;
    private Double avgWaitingSeconds;
    private Double avgServiceSeconds;
}
