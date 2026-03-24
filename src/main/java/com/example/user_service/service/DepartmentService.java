package com.example.user_service.service;

import com.example.user_service.DTO.DepartmentDto;
import com.example.user_service.DTO.user.UserResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DepartmentService {
  Page<DepartmentDto> getAll(Pageable pageable);

  DepartmentDto getById(Short id);

  DepartmentDto create(DepartmentDto departmentDto);

  DepartmentDto update(Short id, DepartmentDto departmentDto);

  void delete(Short id);

  Page<UserResponseDto> getUsers(Short departmentId, Pageable pageable, String search);
}

