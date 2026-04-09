package com.project.manager.presentation.controllers;

import com.project.manager.application.dto.auth.LoginRequestDTO;
import com.project.manager.application.usecases.user.LoginUserUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final LoginUserUseCase loginUseCase;

    public AuthController(LoginUserUseCase loginUseCase){
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDTO dto){
        String token = loginUseCase.execute(dto.getEmail(), dto.getPassword());
        return ResponseEntity.ok(token);
    }
}
