package com.msa.user.adapter.out;

import com.msa.user.application.port.out.PublishUserEventPort;
import com.msa.user.domain.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Slf4j
@Component
public class UserEventPublisherAdapter implements PublishUserEventPort {

    private final RabbitTemplate rabbitTemplate;
    private final String exchange;
    private final String routingKey;

    public UserEventPublisherAdapter(
            RabbitTemplate rabbitTemplate,
            @Value("${app.rabbitmq.exchange:user.exchange}") String exchange,
            @Value("${app.rabbitmq.routing-key:user.created.v1}") String routingKey
    ) {
        this.rabbitTemplate = rabbitTemplate;
        this.exchange = exchange;
        this.routingKey = routingKey;
    }

    @Override
    public void publishUserCreated(User user) {
        String eventId = UUID.randomUUID().toString();
        UserCreatedEventEnvelope envelope = new UserCreatedEventEnvelope(
                new EventMetadata(
                        eventId,
                        "USER_CREATED",
                        "v1",
                        Instant.now().toString(),
                        "user-service"
                ),
                new UserCreatedPayloadV1(
                        user.id(),
                        user.name(),
                        user.email()
                )
        );

        log.info("유저 가입 이벤트 발행: eventId={}, userId={}, routingKey={}", eventId, user.id(), routingKey);
        rabbitTemplate.convertAndSend(exchange, routingKey, envelope);
    }

    public record UserCreatedEventEnvelope(
            EventMetadata metadata,
            UserCreatedPayloadV1 payload
    ) {
    }

    public record EventMetadata(
            String eventId,
            String eventType,
            String eventVersion,
            String timestamp,
            String producer
    ) {
    }

    public record UserCreatedPayloadV1(
            String userId,
            String name,
            String email
    ) {
    }
}
