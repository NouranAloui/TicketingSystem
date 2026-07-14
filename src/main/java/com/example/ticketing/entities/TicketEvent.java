package com.example.ticketing.entities;

import com.example.ticketing.enums.TicketEventType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

/**
 * Maps to public.ticket_events — the audit trail of every ticket state
 * transition. Insert one row per transition (CREATED, CALLED, SERVING,
 * COMPLETED, ON_HOLD, RESUMED, TRANSFERRED, CANCELLED); this table is
 * append-only and feeds the dashboard analytics screen.
 */
@Entity
@Table(name = "ticket_events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@EqualsAndHashCode(of = "id")
public class TicketEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** FK -> tickets.id, ON DELETE CASCADE. */
    @JoinColumn(name = "ticket_id", nullable = false)
    private Integer ticketId;

    /** FK -> counters.id, ON DELETE SET NULL. Null for events with no counter context. */
    @JoinColumn(name = "counter_id")
    private Integer counterId;


    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "event_type", nullable = false, columnDefinition = "ticket_event_type")
    private TicketEventType eventType;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "notes", columnDefinition = "text")
    private String notes;
}
