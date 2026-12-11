package com.msa.user.application.service;

import com.msa.user.application.port.in.CreateUserCommand;
import com.msa.user.application.port.in.CreateUserUseCase;
import com.msa.user.application.port.out.PublishUserEventPort;
import com.msa.user.application.port.out.SaveUserPort;
import com.msa.user.domain.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserCommandService implements CreateUserUseCase {

    private final SaveUserPort saveUserPort;
    private final PublishUserEventPort publishUserEventPort;

    public UserCommandService(
            SaveUserPort saveUserPort,
            PublishUserEventPort publishUserEventPort
    ) {
        this.saveUserPort = saveUserPort;
        this.publishUserEventPort = publishUserEventPort;
    }

    @Override
    @Transactional
    public User createUser(CreateUserCommand command) {
        User newUser = User.create(command.name(), command.email());
        User savedUser = saveUserPort.saveUser(newUser);
        publishUserEventPort.publishUserCreated(savedUser);
        return savedUser;
    }
}
