package com.msa.user.application.service;

import com.msa.user.application.port.in.CreateUserCommand;
import com.msa.user.application.port.in.CreateUserUseCase;
import com.msa.user.application.port.out.PublishUserEventPort;
import com.msa.user.application.port.out.SaveUserPort;
import com.msa.user.domain.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserCommandService implements CreateUserUseCase {

    private static final Logger log = LoggerFactory.getLogger(UserCommandService.class);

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

        log.info("유저 저장 완료, 이벤트 발행 시작: userId={}", savedUser.id());

        publishUserEventPort.publishUserCreated(savedUser);
        return savedUser;
    }
}
