package com.msa.user.application.port.out;

import com.msa.user.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface LoadUserPort {

    List<User> loadAllUsers();

    Optional<User> loadUser(String id);
}
