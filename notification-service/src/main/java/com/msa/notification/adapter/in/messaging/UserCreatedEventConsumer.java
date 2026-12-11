package com.msa.notification.adapter.in.messaging;

import com.msa.notification.application.port.in.SendWelcomeEmailCommand;
import com.msa.notification.application.port.in.SendWelcomeEmailUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class UserCreatedEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(UserCreatedEventConsumer.class);

    private final SendWelcomeEmailUseCase sendWelcomeEmailUseCase;

    public UserCreatedEventConsumer(SendWelcomeEmailUseCase sendWelcomeEmailUseCase) {
        this.sendWelcomeEmailUseCase = sendWelcomeEmailUseCase;
    }

    @RabbitListener(queues = RabbitMqConsumerConfig.QUEUE_NAME)
    public void handleUserCreated(UserCreatedEventEnvelope event) {
        String eventId = event.metadata() != null ? event.metadata().eventId() : "unknown";
        log.info("유저 가입 이벤트 수신: eventId={}", eventId);

        SendWelcomeEmailCommand command = new SendWelcomeEmailCommand(
                event.payload().userId(),
                event.payload().name(),
                event.payload().email()
        );
        sendWelcomeEmailUseCase.sendWelcomeEmail(command);
    }
}
