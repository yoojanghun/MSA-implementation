package com.msa.notification.adapter.in.messaging;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UserCreatedEventEnvelope(
        @JsonAlias("metaData")
        EventMetadata metadata,

        @JsonAlias("payLoad")
        UserCreatedPayloadV1 payload
) {
}
