package com.msa.notification.application.service;

import com.msa.notification.application.port.in.SendWelcomeEmailCommand;
import com.msa.notification.application.port.in.SendWelcomeEmailUseCase;
import com.msa.notification.application.port.out.SendEmailPort;
import com.msa.notification.domain.model.EmailNotification;
import org.springframework.stereotype.Service;

@Service
public class NotificationService implements SendWelcomeEmailUseCase {

    private final SendEmailPort sendEmailPort;

    public NotificationService(SendEmailPort sendEmailPort) {
        this.sendEmailPort = sendEmailPort;
    }

    @Override
    public void sendWelcomeEmail(SendWelcomeEmailCommand command) {
        EmailNotification emailNotification = new EmailNotification(
                command.userId(),
                command.name(),
                command.email()
        );

        sendEmailPort.send(emailNotification);
    }
}
