package com.example.user_service.controller;

import com.example.user_service.DTO.user.UserCreateDto;
import com.example.user_service.DTO.user.UserResponseDto;
import com.example.user_service.DTO.user.UserUpdateDto;
import com.example.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/users")
public class UserController {
  private final String ID_PATH = "/{id}";
  private final String ME_PATH = "/me";

  private final UserService userService;

  @GetMapping(ME_PATH)
  public UserResponseDto getMe(@RequestParam(required = true) UUID userId) {
    return userService.getMe(userId);
  }

  @PatchMapping(ME_PATH)
  public UserResponseDto updateMe(
          @Valid @RequestBody UserUpdateDto userDto,
          @RequestParam UUID userId
  ) {
    return userService.updateMe(userId, userDto);
  }

  @GetMapping(ID_PATH)
  public UserResponseDto getById(@PathVariable("id") UUID userId) {
    return userService.getById(userId);
  }

  @GetMapping
  public Page<UserResponseDto> getAll(
          @RequestParam(defaultValue = "0") int page,
          @RequestParam(defaultValue = "20") int limit,
          @RequestParam(required = false) Short departmentId,
          @RequestParam(required = false) String search
  ) {
    Pageable pageable = PageRequest.of(page, limit);
    return userService.getAll(pageable, departmentId, search);
  }

  @PostMapping
  public UserResponseDto create(@Valid @RequestBody UserCreateDto userDto) {
    return userService.create(userDto);
  }

  @PatchMapping(ID_PATH)
  public UserResponseDto update(
          @PathVariable("id") UUID userId,
          @Valid @RequestBody UserUpdateDto userDto
  ) {
    return userService.update(userId, userDto);
  }

  @DeleteMapping(ID_PATH)
  public void delete(@PathVariable("id") UUID userId) {
    userService.delete(userId);
  }
}
