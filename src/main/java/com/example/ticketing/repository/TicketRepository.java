package com.example.ticketing.repository;

import com.example.ticketing.dto.dashboard.ByCounterSummaryDTO;
import com.example.ticketing.dto.dashboard.ByServiceSummaryDTO;
import com.example.ticketing.dto.dashboard.SummaryDTO;
import com.example.ticketing.entities.Ticket;
import com.example.ticketing.enums.TicketStatus;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


public interface TicketRepository extends JpaRepository<Ticket, Integer> ,
        JpaSpecificationExecutor<Ticket> {

    long countByServiceIdAndCreatedAtAfter(Long serviceId, LocalDateTime createdAt);

    long countByServiceIdAndStatusAndCreatedAtBefore(Long serviceId, TicketStatus ticketStatus, LocalDateTime createdAt);

    Optional<Ticket> findByCounterIdAndStatus(Integer counterId, TicketStatus ticketStatus);

    Optional<Ticket> findFirstByService_IdAndStatusOrderByCreatedAtAsc(
            Integer serviceId,
            TicketStatus status
    );

    List<Ticket> findByStatusIn(List<TicketStatus> statuses);

    List<Ticket> findByServiceId(Long id);

    @Query("""
         SELECT new com.example.ticketing.dto.dashboard.SummaryDTO(
                COUNT(t),
                SUM(CASE WHEN t.status = 'COMPLETED' THEN 1 ELSE 0 END),
                SUM(CASE WHEN t.status = 'CANCELLED' THEN 1 ELSE 0 END),
                AVG(CASE WHEN t.status = 'COMPLETED' THEN t.totalWaitingSeconds END),
                AVG(CASE WHEN t.status = 'COMPLETED' THEN t.totalServiceSeconds END)
            )
        FROM Ticket t
             WHERE (CAST(:from AS timestamp) IS NULL OR t.createdAt >= :from)
                       AND (CAST(:to AS timestamp) IS NULL OR t.createdAt <= :to)
        """)
    SummaryDTO getSummary(@Param("from") LocalDateTime from,
                          @Param("to") LocalDateTime to);

    @Query("""
    SELECT new com.example.ticketing.dto.dashboard.ByServiceSummaryDTO(
        t.service.id,
        t.service.nameEn,
        t.service.nameAr,
        COUNT(t),
        AVG(
            CASE
                WHEN t.status = 'COMPLETED'
                THEN t.totalWaitingSeconds
            END
        )
    )
    FROM Ticket t
    GROUP BY
        t.service.id,
        t.service.nameEn,
        t.service.nameAr
    """)
    @Nullable List<ByServiceSummaryDTO> getSummaryByService();

    @Query("""
        SELECT new com.example.ticketing.dto.dashboard.ByCounterSummaryDTO(
            t.counter.id,
            t.counter.name,
            COUNT(t),
            AVG(CASE WHEN t.status = 'COMPLETED' THEN t.totalServiceSeconds END)
        )
        FROM Ticket t
        GROUP BY t.counter.id , t.counter.name
        """)
    @Nullable List<ByCounterSummaryDTO> getSummaryByCounter();
}
