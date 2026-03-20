package com.project.manager.application.services;

import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordService {

    private final PasswordEncoder encoder;

    public PasswordService(PasswordEncoder encoder){
        this.encoder = encoder;
    }

    public String hash(String password){
        return encoder.encode(password);
    }
}
