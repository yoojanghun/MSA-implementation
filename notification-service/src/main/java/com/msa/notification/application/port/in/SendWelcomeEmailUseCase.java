package com.msa.notification.application.port.in;

public interface SendWelcomeEmailUseCase {
    void sendWelcomeEmail(SendWelcomeEmailCommand command);
}
