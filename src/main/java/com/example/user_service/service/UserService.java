package com.example.user_service.service;

import com.example.user_service.DTO.UserDto;
import com.example.user_service.DTO.UserWithIdDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface UserService {
  UserDto getMe(UUID userId);

  UserDto updateMe(UUID userId, UserDto userDto);

  UserDto getById(UUID userId);

  Page<UserDto> getAll(Pageable pageable, Short departmentId, String search);

  UserDto create(UserWithIdDto userDto);

  UserDto update(UUID userId, UserDto userDto);

  void delete(UUID userId);
}
