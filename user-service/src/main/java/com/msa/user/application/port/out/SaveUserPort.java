package com.msa.user.application.port.out;

import com.msa.user.domain.model.User;

public interface SaveUserPort {
    User saveUser(User user);
}
