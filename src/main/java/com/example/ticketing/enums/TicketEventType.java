package com.example.ticketing.enums;

/**
 * Mirrors the Postgres native enum `ticket_event_type`.
 * CREATE TYPE public.ticket_event_type AS ENUM
 *   ('CREATED', 'CALLED', 'SERVING', 'COMPLETED', 'ON_HOLD',
 *    'RESUMED', 'TRANSFERRED', 'CANCELLED');
 */
public enum TicketEventType {
    CREATED,
    CALLED,
    SERVING,
    COMPLETED,
    ON_HOLD,
    RESUMED,
    TRANSFERRED,
    CANCELLED
}
