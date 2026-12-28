package com.customer.main;

public record CustomerRecord(
        int id,
        String name,
        String email) {

    public CustomerRecord {
        email = email.trim().toLowerCase();
    }
}