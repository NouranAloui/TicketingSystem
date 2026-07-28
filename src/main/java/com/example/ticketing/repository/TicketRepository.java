package com.example.ticketing.repository;

import com.example.ticketing.entities.Ticket;
import com.example.ticketing.enums.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {
    long countByServiceIdAndCreatedAtAfter(Long serviceId, LocalDateTime createdAt);

    long countByServiceIdAndStatusAndCreatedAtBefore(Long serviceId, TicketStatus ticketStatus, LocalDateTime createdAt);

    Optional<Ticket> findByCounterIdAndStatus(Integer counterId, TicketStatus ticketStatus);

    Optional<Ticket> findFirstByService_IdAndStatusOrderByCreatedAtAsc(
            Integer serviceId,
            TicketStatus status
    );

    List<Ticket> findByStatusIn(List<TicketStatus> statuses);

    List<Ticket> findByServiceId(Long id);
}
