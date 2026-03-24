package com.example.user_service.service;

import com.example.user_service.DTO.user.UserCreateDto;
import com.example.user_service.DTO.user.UserResponseDto;
import com.example.user_service.DTO.user.UserUpdateDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface UserService {
  UserResponseDto getMe(UUID userId);

  UserResponseDto updateMe(UUID userId, UserUpdateDto userDto);

  UserResponseDto getById(UUID userId);

  Page<UserResponseDto> getAll(Pageable pageable, Short departmentId, String search);

  UserResponseDto create(UserCreateDto userDto);

  UserResponseDto update(UUID userId, UserUpdateDto userDto);

  void delete(UUID userId);
}
