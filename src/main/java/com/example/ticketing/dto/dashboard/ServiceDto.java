package com.example.ticketing.dto.dashboard;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@NoArgsConstructor
@Data
public class ServiceDto {

    private String nameEn;
    private String nameAr;
    private String symbol;
    private String serviceType;
    private Integer minServiceTimeSec;
    private Integer minServiceTimeAfterHoldSec;
    private Integer maxServiceTimeSec;
    private Integer maxWaitingTimeSec;

}
