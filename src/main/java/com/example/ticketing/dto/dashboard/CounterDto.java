package com.example.ticketing.dto.dashboard;

import com.example.ticketing.entities.User;
import com.example.ticketing.enums.CounterStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CounterDto {

    private Integer id;
    private String name;
    @Enumerated(EnumType.STRING)
    private CounterStatus status = CounterStatus.CLOSED;
    private String currentEmployeeName;
    private String currentEmployeeLoginName;

}
