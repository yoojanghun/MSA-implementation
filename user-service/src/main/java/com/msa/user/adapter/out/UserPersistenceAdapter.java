package com.msa.user.adapter.out;

import com.msa.user.application.port.out.LoadUserPort;
import com.msa.user.application.port.out.SaveUserPort;
import com.msa.user.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class UserPersistenceAdapter implements LoadUserPort, SaveUserPort {

    private final UserJpaRepository userJpaRepository;

    @Override
    public List<User> loadAllUsers() {
        return userJpaRepository.findAll().stream()
                .map(UserJpaEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<User> loadUser(String id) {
        return userJpaRepository.findById(id)
                .map(UserJpaEntity::toDomain);
    }

    @Override
    public User saveUser(User user) {
        UserJpaEntity saved = userJpaRepository.save(UserJpaEntity.from(user));
        return saved.toDomain();
    }
}
