package com.example.user_service.DTO.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class UserResponseDto {
  private String firstName;
  private String lastName;
  private String phone;
  private String position;
  private Short departmentId;
}
