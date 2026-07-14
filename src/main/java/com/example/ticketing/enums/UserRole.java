package com.example.ticketing.enums;

/**
 * Mirrors the Postgres native enum `user_role`.
 * CREATE TYPE public.user_role AS ENUM ('manager', 'employee');
 */
public enum UserRole {
    EMPLOYEE,
    MANAGER;
}
