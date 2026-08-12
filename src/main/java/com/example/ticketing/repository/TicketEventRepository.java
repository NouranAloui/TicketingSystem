package com.example.ticketing.repository;

import com.example.ticketing.dto.dashboard.TicketEventDTO;
import com.example.ticketing.entities.TicketEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;

public interface TicketEventRepository extends JpaRepository<TicketEvent, Integer> {
    List<TicketEvent> findByTicketIdOrderByCreatedAtAsc(Integer id);
}
