package com.example.ticketing.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/**
 * Maps to public.services.
 * Named ServiceEntity (not "Service") to avoid colliding with
 * org.springframework.stereotype.Service.
 */
@Entity
@Table(name = "services")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@EqualsAndHashCode(of = "id")
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name_en", length = 100, nullable = false)
    @NotBlank
    private String nameEn;

    @Column(name = "name_ar", length = 100, nullable = false)
    @NotBlank
    private String nameAr;

    @Column(name = "symbol", length = 20)
    private String symbol;

    @Column(name = "service_type", length = 100, nullable = false)
    @NotBlank
    private String serviceType;

    @Column(name = "min_service_time_sec", nullable = false)
    @Positive
    private Integer minServiceTimeSec;

    @Column(name = "min_service_time_after_hold_sec", nullable = false)
    @Positive
    private Integer minServiceTimeAfterHoldSec;

    @Column(name = "max_service_time_sec", nullable = false)   // renamed
    @Positive
    private Integer maxServiceTimeSec;

    @Column(name = "max_waiting_time_sec", nullable = false)   // renamed
    @Positive
    private Integer maxWaitingTimeSec;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
