package com.example.ticketing.repository.specification;


import com.example.ticketing.entities.Ticket;
import com.example.ticketing.enums.TicketStatus;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TicketSpecifications {
    //build one query object piece by piece, only including the filters
    // that were actually sent, and Spring Data assembles the final SQL

    public static Specification<Ticket> hasStatus(TicketStatus status) {
        return (root, query, cb) ->
                status == null ? null : cb.equal(root.get("status"), status);
    }

    public static Specification<Ticket> hasServiceId(Integer serviceId) {
        return (root, query, cb) ->
                serviceId == null ? null : cb.equal(root.get("service").get("id"), serviceId);
    }

    public static Specification<Ticket> hasCounterId(Integer counterId) {
        return (root, query, cb) ->
                counterId == null ? null : cb.equal(root.get("counter").get("id"), counterId);
    }

    public static Specification<Ticket> onDate(LocalDate date) {
        if (date == null) return (root, query, cb) -> null;
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();
        // start <= createdAt <= end
        //start:end = 24 hours
        return (root, query, cb) ->
                cb.between(root.get("createdAt"), start, end);
    }
}