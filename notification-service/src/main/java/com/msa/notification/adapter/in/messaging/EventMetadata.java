package com.msa.notification.adapter.in.messaging;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EventMetadata(
        String eventId,
        String eventType,
        String eventVersion,
        String timestamp,
        String producer
) {
}
