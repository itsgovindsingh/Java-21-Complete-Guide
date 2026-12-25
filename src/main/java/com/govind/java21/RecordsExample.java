package com.govind.java21;

public final class RecordsExample {
    private RecordsExample() { }

    public record Developer(String name, String role) {
        public Developer {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("name must not be blank");
            }
            if (role == null || role.isBlank()) {
                throw new IllegalArgumentException("role must not be blank");
            }
        }
    }
}
