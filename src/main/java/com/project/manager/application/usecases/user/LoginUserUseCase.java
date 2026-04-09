package com.project.manager.application.usecases.user;

import com.project.manager.application.services.jwt.JwtService;
import com.project.manager.domain.entities.User;
import com.project.manager.domain.repositories.UserRepository;
import com.project.manager.presentation.exceptions.CredentialsException;

public class LoginUserUseCase {

    private final UserRepository repository;
    private final JwtService jwtService;

    public LoginUserUseCase(UserRepository repository, JwtService jwtService){
        this.repository = repository;
        this.jwtService = jwtService;
    }

    public String execute(String email, String password){

        User user = repository.findByEmail(email)
                .orElseThrow(() -> new CredentialsException("Invalid credentials"));

        if(!user.getPassword().equals(password)){
            throw new CredentialsException("Invalid credentials");
        }

        return jwtService.generateToken(user);
    }

}
