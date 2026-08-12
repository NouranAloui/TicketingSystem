package com.example.ticketing.dto.dashboard;

import com.example.ticketing.enums.TicketEventType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketEventDTO {
    private TicketEventType eventType;
    private LocalDateTime createdAt;
    private Integer counterId;
    private String notes;
}
