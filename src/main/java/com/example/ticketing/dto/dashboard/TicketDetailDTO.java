package com.example.ticketing.dto.dashboard;

import com.example.ticketing.enums.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketDetailDTO {
    private Integer id;
    private String ticketNumber;
    private Integer serviceId;
    private String serviceName;
    private Integer counterId;
    private String counterName;
    private TicketStatus status;
    private String phoneNumber;
    private LocalDateTime createdAt;
    private LocalDateTime calledAt;
    private LocalDateTime servingAt;
    private LocalDateTime completedAt;
    private Integer totalWaitingSeconds;
    private Integer totalServiceSeconds;
    private List<TicketEventDTO> events;
}
