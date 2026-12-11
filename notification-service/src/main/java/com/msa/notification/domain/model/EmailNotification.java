package com.msa.notification.domain.model;

public record EmailNotification(
        String userId,
        String name,
        String email
) {
}
