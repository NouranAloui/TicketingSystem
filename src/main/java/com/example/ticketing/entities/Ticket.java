package com.example.ticketing.entities;

import com.example.ticketing.enums.TicketStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;


@Entity
@Table(name = "tickets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@EqualsAndHashCode(of = "id")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ticket_number", length = 20, nullable = false, unique = true)
    @NotBlank
    private String ticketNumber;

    /** FK -> services.id. No cascade delete — services are soft-deleted, never removed. */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "service_id", nullable = false)
    private ServiceEntity service;

    /** FK -> counters.id, ON DELETE SET NULL. Null while WAITING. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "counter_id")
    private Counter counter;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "status", nullable = false, columnDefinition = "ticket_status")
    @Builder.Default
    private TicketStatus status = TicketStatus.WAITING;

    @Column(name = "phone_number", length = 20, nullable = false)
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Phone number must be 10-15 digits, optionally starting with +")
    private String phoneNumber;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "called_at")
    private LocalDateTime calledAt;

    @Column(name = "serving_at")
    private LocalDateTime servingAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "total_waiting_seconds", nullable = false)
    @Builder.Default
    private Integer totalWaitingSeconds = 0;

    @Column(name = "total_service_seconds", nullable = false)
    @Builder.Default
    private Integer totalServiceSeconds = 0;
}
