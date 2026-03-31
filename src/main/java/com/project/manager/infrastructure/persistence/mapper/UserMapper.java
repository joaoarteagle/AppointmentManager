package com.project.manager.infrastructure.persistence.mapper;
import com.project.manager.application.dto.user.CreateUserRequestDTO;
import com.project.manager.application.dto.user.UserResponseDTO;
import com.project.manager.domain.entities.User;
import com.project.manager.infrastructure.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toDomain(UserEntity entity);

    UserEntity toEntity(User user);

    @Mapping(target = "id", ignore = true)
    User toDomain(CreateUserRequestDTO dto);

    UserResponseDTO toResponseDTO(User user);
}
