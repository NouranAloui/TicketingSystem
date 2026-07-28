package com.example.ticketing.dto.dashboard;

import com.example.ticketing.enums.CounterStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateCounterRequest {

    private String name;
    @Enumerated(EnumType.STRING)
    private CounterStatus status = CounterStatus.CLOSED;
}
