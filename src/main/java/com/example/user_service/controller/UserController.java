package com.example.user_service.controller;

import com.example.user_service.DTO.UserDto;
import com.example.user_service.DTO.UserWithIdDto;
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

  private final UserService userService;

  @GetMapping("me")
  public UserDto getMe(@RequestParam(required = true) UUID userId) {
    return userService.getMe(userId);
  }

  @PutMapping("me")
  public UserDto updateMe(
          @Valid @RequestBody UserDto userDto,
          @RequestParam UUID userId
  ) {
    return userService.updateMe(userId, userDto);
  }

  @GetMapping("{id}")
  public UserDto getById(@PathVariable("id") UUID userId) {
    return userService.getById(userId);
  }

  @GetMapping("")
  public Page<UserDto> getAll(
          @RequestParam(defaultValue = "0") int page,
          @RequestParam(defaultValue = "20") int limit,
          @RequestParam(required = false) Short departmentId,
          @RequestParam(required = false) String search
  ) {
    Pageable pageable = PageRequest.of(page, limit);
    return userService.getAll(pageable, departmentId, search);
  }

  @PostMapping("")
  public UserDto create(@Valid @RequestBody UserWithIdDto userDto) {
    return userService.create(userDto);
  }

  @PutMapping("{id}")
  public UserDto update(
          @PathVariable("id") UUID userId,
          @Valid @RequestBody UserDto userDto
  ) {
    return userService.update(userId, userDto);
  }

  @DeleteMapping("{id}")
  public void delete(@PathVariable("id") UUID userId) {
    userService.delete(userId);
  }
}
