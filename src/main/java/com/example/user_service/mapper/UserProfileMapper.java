package com.example.user_service.mapper;

import com.example.user_service.DTO.user.UserCreateDto;
import com.example.user_service.DTO.user.UserResponseDto;
import com.example.user_service.entity.UserProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring")
public interface UserProfileMapper {
  @Mapping(
          target = "departmentId",
          expression = "java(entity.getDepartment() != null ? entity.getDepartment().getId() : null)"
  )
  UserResponseDto toDto(UserProfile entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "department", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  UserProfile toEntity(UserCreateDto dto);
}
