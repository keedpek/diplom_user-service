package com.example.user_service.controller;

import com.example.user_service.DTO.DepartmentDto;
import com.example.user_service.DTO.user.UserResponseDto;
import com.example.user_service.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/departments")
public class DepartmentController {
  private final String ID_PATH = "/{id}";
  private final String USERS_PATH = "/{id}/users";

  private final DepartmentService departmentService;

  @GetMapping
  public Page<DepartmentDto> getAll(
          @RequestParam(defaultValue = "0") int page,
          @RequestParam(defaultValue = "20") int limit
  ) {
    Pageable pageable = PageRequest.of(page, limit);
    return departmentService.getAll(pageable);
  }

  @GetMapping(ID_PATH)
  public DepartmentDto getById(@PathVariable("id") Short id) {
    return departmentService.getById(id);
  }

  @PostMapping
  public DepartmentDto create(@Valid @RequestBody DepartmentDto departmentDto) {
    return departmentService.create(departmentDto);
  }

  @PatchMapping(ID_PATH)
  public DepartmentDto update(
          @PathVariable("id") Short id,
          @Valid @RequestBody DepartmentDto departmentDto
  ) {
    return departmentService.update(id, departmentDto);
  }

  @DeleteMapping(ID_PATH)
  public void delete(@PathVariable("id") Short id) {
    departmentService.delete(id);
  }

  @GetMapping(USERS_PATH)
  public Page<UserResponseDto> getUsers(
          @PathVariable("id") Short id,
          @RequestParam(defaultValue = "0") int page,
          @RequestParam(defaultValue = "20") int limit,
          @RequestParam(required = false) String search
  ) {
    Pageable pageable = PageRequest.of(page, limit);
    return departmentService.getUsers(id, pageable, search);
  }
}

