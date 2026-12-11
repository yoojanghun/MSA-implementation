package com.msa.notification.adapter.in.messaging;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UserCreatedPayloadV1(
        String userId,
        String name,
        String email
) {
}
