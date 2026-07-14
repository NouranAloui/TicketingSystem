package com.example.ticketing.enums;

/**
 * counters.status is a plain varchar(20) with a CHECK constraint
 * (ANY ('open', 'closed')) — not a Postgres native enum type,
 * so it needs an AttributeConverter (see CounterStatusConverter)
 * rather than @JdbcTypeCode(SqlTypes.NAMED_ENUM).
 */
public enum CounterStatus {
    OPEN,
    CLOSED
}
