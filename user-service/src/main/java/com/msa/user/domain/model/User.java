package com.msa.user.domain.model;

import java.util.UUID;

public record User(
        String id,
        String name,
        String email
) {
    public static User create(String name, String email) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email must not be blank");
        }

        return new User(
                UUID.randomUUID().toString(),
                name,
                email
        );
    }
}
