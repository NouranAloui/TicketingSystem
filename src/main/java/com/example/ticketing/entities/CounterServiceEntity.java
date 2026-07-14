package com.example.ticketing.entities;

import jakarta.persistence.*;
import lombok.*;

/**
 * Maps to public.counter_services — the many-to-many join between
 * counters and services (which counter can serve which service).
 *
 * Modeled as its own entity (rather than a plain @ManyToMany) so it's
 * easy to extend later (e.g. add a priority/order column) without a
 * schema rewrite.
 */
@Entity
@Table(name = "counter_services")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class CounterServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JoinColumn(name = "counter_id", nullable = false)
    private Integer counterId;

    @JoinColumn(name = "service_id", nullable = false)
    private Integer serviceId;
}
