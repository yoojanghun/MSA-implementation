package com.msa.user.application.port.in;

public record CreateUserCommand(
        String name,
        String email
) {
}
