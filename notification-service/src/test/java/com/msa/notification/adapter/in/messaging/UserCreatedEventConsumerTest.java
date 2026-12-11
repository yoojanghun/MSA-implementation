package com.msa.notification.adapter.in.messaging;

import com.msa.notification.application.port.in.SendWelcomeEmailCommand;
import com.msa.notification.application.port.in.SendWelcomeEmailUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

// 수신된 UserCreatedEventEnvelope 객체로부터 UseCase가 올바르게 호출되는지 검증
class UserCreatedEventConsumerTest {

    private SendWelcomeEmailUseCase sendWelcomeEmailUseCase;
    private UserCreatedEventConsumer userCreatedEventConsumer;

    @BeforeEach
    void setUp() {
        sendWelcomeEmailUseCase = mock(SendWelcomeEmailUseCase.class);
        userCreatedEventConsumer = new UserCreatedEventConsumer(sendWelcomeEmailUseCase);
    }

    @Test
    @DisplayName("메시지를 수신하면 파싱하여 UseCase로 커맨드 전달")
    void handleUserCreated_success() {
        // Given
        UserCreatedEventEnvelope event = new UserCreatedEventEnvelope(
                new EventMetadata(
                        "event-uuid-1234",
                        "USER_CREATED",
                        "v1",
                        "2026-11-24T17:40:00Z",
                        "user-service"
                ),
                new UserCreatedPayloadV1(
                        "user-uuid-001",
                        "홍길동",
                        "test@example.com"
                )
        );

        // When
        userCreatedEventConsumer.handleUserCreated(event);

        // Then
        verify(sendWelcomeEmailUseCase, times(1)).sendWelcomeEmail(argThat((SendWelcomeEmailCommand cmd) ->
                "user-uuid-001".equals(cmd.userId()) &&
                "홍길동".equals(cmd.name()) &&
                "test@example.com".equals(cmd.email())
        ));
    }
}
