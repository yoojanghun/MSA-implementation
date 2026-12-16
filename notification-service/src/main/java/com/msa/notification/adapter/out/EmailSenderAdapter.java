package com.msa.notification.adapter.out;

import com.msa.notification.application.port.out.SendEmailPort;
import com.msa.notification.domain.model.EmailNotification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailSenderAdapter implements SendEmailPort {

    @Override
    public void send(EmailNotification emailNotification) {
        log.info("환영 이메일 발송 완료: userId={}, name={}, email={}",
                emailNotification.userId(),
                emailNotification.name(),
                emailNotification.email());
    }
}
