package com.example.ticketing.dto.lcd;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TicketToDisplay {
    private String counterName;
    private String ticketNumber;
    private String serviceNameAr;
    private String serviceNameEn;
    private String status;
}
