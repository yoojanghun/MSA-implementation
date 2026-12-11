package com.msa.user.application.port.in;

import com.msa.user.domain.model.User;

public interface CreateUserUseCase {
    User createUser(CreateUserCommand command);
}
