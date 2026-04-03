package com.example.user_service.DTO.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class UserResponseDto {
  private String firstName;
  private String lastName;
  private String phone;
  private String position;
  private Short departmentId;
}
