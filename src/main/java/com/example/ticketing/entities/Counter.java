package com.example.ticketing.entities;

import com.example.ticketing.enums.CounterStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

/**
 * Maps to public.counters.
 * status is stored as lowercase varchar('open'/'closed'), converted via
 * CounterStatusConverter (registered with autoApply = true).
 */
@Entity
@Table(name = "counters")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"counterServices"})
@EqualsAndHashCode(of = "id")
public class Counter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", length = 100, nullable = false)
    @NotBlank
    private String name;

    @Column(name = "status", length = 20, nullable = false)
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private CounterStatus status = CounterStatus.CLOSED;

    /**
     * FK -> users.login_name, ON DELETE SET NULL.
     * Nullable: a counter has no logged-in employee outside a shift.
     */
    //Hibernate does not fetch the User right away. It only runs
    // the extra query the moment you actually call
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_employee_id", referencedColumnName = "login_name")
    private User currentEmployee;

}
