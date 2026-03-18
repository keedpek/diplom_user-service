package com.example.user_service.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class UserWithIdDto {
  private UUID userId;
  private String firstName;
  private String lastName;
  private String phone;
  private String position;
  private Short departmentId;
}
