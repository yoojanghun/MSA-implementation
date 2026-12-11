package com.msa.user.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UserTest {

    @Test
    @DisplayName("이름과 이메일이 정상이면 id가 자동 부여된 User객체가 생성된다")
    void createUser_success() {
        User user = User.create("홍길동", "test@example.com");

        assertNotNull(user.id());
        assertEquals("홍길동", user.name());
        assertEquals("test@example.com", user.email());
    }

    @Test
    @DisplayName("이름이 공백이면 생성 거부됨")
    void createUser_blankName_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
                User.create("    ", "test@example.com")
        );
    }

    @Test
    @DisplayName("이메일이 공백이면 생성 거부됨")
    void createUser_blankEmail_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
                User.create("홍길동", "      ")
        );
    }
}
