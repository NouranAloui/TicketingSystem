package com.example.ticketing.repository;

import com.example.ticketing.entities.Counter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CounterRepository extends JpaRepository<Counter, Integer> {
}
