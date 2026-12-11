package com.msa.user.application.service;

import com.msa.user.application.port.in.CreateUserCommand;
import com.msa.user.application.port.out.PublishUserEventPort;
import com.msa.user.application.port.out.SaveUserPort;
import com.msa.user.domain.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// user 정보 DB 저장, MQ 발행
class UserCommandServiceTest {

    private SaveUserPort saveUserPort;
    private PublishUserEventPort publishUserEventPort;
    private UserCommandService userCommandService;

    @BeforeEach
    void setup() {
        saveUserPort = mock(SaveUserPort.class);
        publishUserEventPort = mock(PublishUserEventPort.class);
        userCommandService = new UserCommandService(saveUserPort, publishUserEventPort);
    }

    @Test
    @DisplayName("DB 저장 성공한 이후 RabbitMQ event 순서대로 발행")
    void createUser_success_publishEventAfterDBSave() {
        // Given
        CreateUserCommand command = new CreateUserCommand("홍길동", "test@example.com");
        User savedUser = new User("user-uuid-1234", "홍길동", "test@example.com");
        when(saveUserPort.saveUser(any(User.class))).thenReturn(savedUser);

        // When
        User result = userCommandService.createUser(command);

        // Then
        assertEquals("홍길동", result.name());
        assertEquals("test@example.com", result.email());

        InOrder order = inOrder(saveUserPort, publishUserEventPort);
        order.verify(saveUserPort).saveUser(any(User.class));
        order.verify(publishUserEventPort).publishUserCreated(result);
    }

    @Test
    @DisplayName("DB 저장 실패 시 RabbitMQ event 발행 안 됨")
    void createUser_dbFail_shouldNotPublishEvent() {
        // Given
        CreateUserCommand command = new CreateUserCommand("홍길동", "test@example.com");
        when(saveUserPort.saveUser(any(User.class))).thenThrow(new RuntimeException("Database 오류"));

        // When & Then
        assertThrows(RuntimeException.class, () ->
                userCommandService.createUser(command)
        );

        // MQ 메서드는 호출되지 말아야 함
        verify(publishUserEventPort, never()).publishUserCreated(any(User.class));
    }
}
