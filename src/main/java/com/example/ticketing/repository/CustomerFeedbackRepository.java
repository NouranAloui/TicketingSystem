package com.example.ticketing.repository;

import com.example.ticketing.entities.CustomerFeedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CustomerFeedbackRepository extends JpaRepository<CustomerFeedback, Integer> {
    //get Avg rating
    @Query("SELECT AVG(c.rating) FROM CustomerFeedback c")
    Double getAvgRating();

    boolean existsByTicketId(Integer ticketId);
}
