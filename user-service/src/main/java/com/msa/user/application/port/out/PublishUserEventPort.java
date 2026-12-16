package com.msa.user.application.port.out;

import com.msa.user.domain.model.User;

public interface PublishUserEventPort {
    void publishUserCreated(User user);
}
