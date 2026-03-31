package com.project.manager.application.usecases.user;

import com.project.manager.application.dto.user.UserResponseDTO;
import com.project.manager.domain.entities.User;
import com.project.manager.domain.repositories.UserRepository;
import com.project.manager.infrastructure.persistence.mapper.UserMapper;
import com.project.manager.presentation.exceptions.NotFoundException;


public class FindUserByIdUseCase {

    private final UserRepository repository;
    private final UserMapper mapper;

    public FindUserByIdUseCase(UserRepository repository, UserMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    public UserResponseDTO execute(Long id){
       User user = repository.findById(id)
                     .orElseThrow(() -> new NotFoundException("User with id:"+ id +" not found"));
        return mapper.toResponseDTO(user);
    }
}
