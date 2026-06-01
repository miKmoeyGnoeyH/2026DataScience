package com.example.datamesh.auth;

public enum Role {
    INTERNAL,
    RESEARCHER,
    COMMERCIAL,
    ADMIN;

    public static Role fromHeader(String value) {
        if (value == null) return null;
        try {
            return Role.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
