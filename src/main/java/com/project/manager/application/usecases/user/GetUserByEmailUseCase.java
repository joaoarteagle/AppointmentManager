package com.project.manager.application.usecases.user;
import com.project.manager.domain.entities.User;
import com.project.manager.domain.repositories.UserRepository;
import com.project.manager.presentation.exceptions.NotFoundException;
public class GetUserByEmailUseCase {

    private final UserRepository repository;

    public GetUserByEmailUseCase(UserRepository repository){
        this.repository = repository;
    }

    public User execute(String email){
        return repository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }
}
