package com.project.manager.application.usecases.user;
import com.project.manager.application.dto.user.CreateUserRequestDTO;
import com.project.manager.application.dto.user.UserResponseDTO;
import com.project.manager.application.services.PasswordService;
import com.project.manager.domain.entities.User;
import com.project.manager.domain.repositories.UserRepository;
import com.project.manager.infrastructure.persistence.mapper.UserMapper;
import com.project.manager.presentation.exceptions.BusinessException;


public class RegisterUserUseCase {

    private final UserRepository repository;
    private final PasswordService passwordService;
    private final UserMapper mapper;

    public RegisterUserUseCase(UserRepository repository, PasswordService passwordService, UserMapper mapper){
        this.repository = repository;
        this.passwordService = passwordService;
        this.mapper = mapper;
    }

    public UserResponseDTO execute(CreateUserRequestDTO dto){

        if(repository.findByEmail(dto.getEmail()).isPresent()){
            throw new BusinessException("Email já existe");
        }

        User domain = mapper.toDomain(dto);
        domain.setPassword(passwordService.hash(dto.getPassword()));

        User savedUser = repository.save(domain);

        return mapper.toResponseDTO(savedUser);
    }
}
