package com.msa.notification.application.port.out;

import com.msa.notification.domain.model.EmailNotification;

public interface SendEmailPort {
    void send(EmailNotification emailNotification);
}
