package com.example.ticketing.dto.kiosk;

import com.example.ticketing.enums.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TicketDTO {
    private Integer id;
    private String ticketNumber;
    private Integer serviceId;
    private TicketStatus status;
    private LocalDateTime createdAt;
    private int peopleAheadInQueue;
    private String smsStatus;
}
