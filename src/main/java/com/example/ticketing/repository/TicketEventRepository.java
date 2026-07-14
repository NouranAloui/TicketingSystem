package com.example.ticketing.repository;

import com.example.ticketing.entities.TicketEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketEventRepository extends JpaRepository<TicketEvent, Integer> {
}
