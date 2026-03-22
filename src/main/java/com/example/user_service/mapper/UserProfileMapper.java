package com.example.user_service.mapper;

import com.example.user_service.DTO.UserDto;
import com.example.user_service.DTO.UserWithIdDto;
import com.example.user_service.entity.UserProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring")
public interface UserProfileMapper {
  @Mapping(target = "departmentId", expression = "java(entity.getDepartment().getId())")
  UserDto toDto(UserProfile entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "department", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  UserProfile toEntity(UserWithIdDto dto);
}
