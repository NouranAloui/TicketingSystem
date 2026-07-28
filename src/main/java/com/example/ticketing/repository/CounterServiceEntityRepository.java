package com.example.ticketing.repository;

import com.example.ticketing.entities.CounterServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CounterServiceEntityRepository extends JpaRepository<CounterServiceEntity, Integer> {
    List<CounterServiceEntity> findByCounterId(Integer counterId);

    void deleteByCounterId(Integer id);
}
