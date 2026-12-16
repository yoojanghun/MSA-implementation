package com.msa.user.adapter.out;

import com.msa.user.domain.model.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "users")
public class UserJpaEntity {

    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    private UserJpaEntity(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public static UserJpaEntity from(User user) {
        return new UserJpaEntity(user.id(), user.name(), user.email());
    }

    public User toDomain() {
        return new User(id, name, email);
    }
}
