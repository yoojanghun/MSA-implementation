package com.msa.notification.application.port.in;

public record SendWelcomeEmailCommand(
        String userId,
        String name,
        String email
) {
}
