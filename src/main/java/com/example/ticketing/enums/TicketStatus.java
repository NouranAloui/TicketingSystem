package com.example.ticketing.enums;

/**
 * Mirrors the Postgres native enum `ticket_status`.
 * CREATE TYPE public.ticket_status AS ENUM
 *   ('WAITING', 'CALLED', 'SERVING', 'ON_HOLD', 'COMPLETED', 'CANCELLED');
 */
public enum TicketStatus {
    WAITING,
    CALLED,
    SERVING,
    ON_HOLD,
    COMPLETED,
    CANCELLED
}
