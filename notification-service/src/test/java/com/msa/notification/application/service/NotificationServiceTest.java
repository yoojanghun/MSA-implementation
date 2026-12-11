package com.msa.notification.application.service;

import com.msa.notification.application.port.in.SendWelcomeEmailCommand;
import com.msa.notification.application.port.out.SendEmailPort;
import com.msa.notification.domain.model.EmailNotification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

// UseCase 요청 시 SendEmailPort로 올바른 정보가 전달
class NotificationServiceTest {

    private SendEmailPort sendEmailPort;
    private NotificationService notificationService;

    @BeforeEach
    void setUp() {
        sendEmailPort = mock(SendEmailPort.class);
        notificationService = new NotificationService(sendEmailPort);
    }

    @Test
    @DisplayName("SendWelcomeEmailCommand를 받으면 send 호출")
    void sendWelcomeEmail_success() {
        // Given
        SendWelcomeEmailCommand command = new SendWelcomeEmailCommand(
                "user-1234",
                "홍길동",
                "test@example.com"
        );

        // When
        notificationService.sendWelcomeEmail(command);

        // Then
        verify(sendEmailPort, times(1)).send(argThat((EmailNotification n) ->
                "user-1234".equals(n.userId()) &&
                "홍길동".equals(n.name()) &&
                "test@example.com".equals(n.email())
        ));
    }
}
