package com.msa.user.adapter.in;

import com.msa.user.application.port.in.CreateUserCommand;
import com.msa.user.application.port.in.CreateUserUseCase;
import com.msa.user.application.port.out.LoadUserPort;
import com.msa.user.domain.model.User;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserGraphqlController {

    private final CreateUserUseCase createUserUseCase;
    private final LoadUserPort loadUserPort;

    public UserGraphqlController(
            CreateUserUseCase createUserUseCase,
            LoadUserPort loadUserPort
    ) {
        this.createUserUseCase = createUserUseCase;
        this.loadUserPort = loadUserPort;
    }

    @MutationMapping
    public UserResponse createUser(@Argument CreateUserInput input) {
        CreateUserCommand command = new CreateUserCommand(input.name(), input.email());
        User createdUser = createUserUseCase.createUser(command);
        return UserResponse.from(createdUser);
    }

    @QueryMapping
    public UserResponse findUser(@Argument String id) {
        return loadUserPort.loadUser(id)
                .map(UserResponse::from)
                .orElse(null);
    }

    @QueryMapping
    public List<UserResponse> findAllUsers() {
        return loadUserPort.loadAllUsers().stream()
                .map(UserResponse::from)
                .toList();
    }

    public record CreateUserInput(
            String name,
            String email
    ) {
    }

    public record UserResponse(
            String id,
            String name,
            String email
    ) {
        public static UserResponse from(User user) {
            return new UserResponse(user.id(), user.name(), user.email());
        }
    }
}
