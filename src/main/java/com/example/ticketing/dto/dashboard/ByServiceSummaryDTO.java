package com.example.ticketing.dto.dashboard;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@AllArgsConstructor
@NoArgsConstructor
public class ByServiceSummaryDTO {
    private Integer serviceId;
    private String serviceNameEn;
    private String serviceNameAr;
    private Long totalTickets;
    private Double avgWaitingSeconds;
}
