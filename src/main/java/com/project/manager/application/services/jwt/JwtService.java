package com.project.manager.application.services.jwt;

import com.project.manager.domain.entities.User;

public interface JwtService {
    String generateToken(User user);
    String validateAndExtractEmail(String token);
}
