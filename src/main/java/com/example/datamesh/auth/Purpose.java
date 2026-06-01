package com.example.datamesh.auth;

public enum Purpose {
    TREATMENT,
    RESEARCH,
    COMMERCIAL,
    AUDIT;

    public static Purpose fromHeader(String value) {
        if (value == null) return null;
        try {
            return Purpose.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
