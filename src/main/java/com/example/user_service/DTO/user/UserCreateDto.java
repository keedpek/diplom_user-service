package com.example.user_service.DTO.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserCreateDto {

  @NotNull(message = "Идентификатор пользователя обязателен")
  private UUID userId;

  @NotBlank(message = "Имя обязательно")
  @Size(min = 2, max = 100, message = "Имя от 2 до 100 символов")
  private String firstName;

  @NotBlank(message = "Фамилия обязательна")
  @Size(min = 2, max = 100, message = "Фамилия от 2 до 100 символов")
  private String lastName;

  @Pattern(
          regexp = "^(\\+\\d{1,3}[- ]?)?\\(?\\d{3}\\)?[- ]?\\d{3}[- ]?\\d{4}$",
          message = "Неверный формат телефона"
  )
  private String phone;

  @Size(max = 150, message = "Должность не длиннее 150 символов")
  private String position;

  @Positive(message = "Идентификатор отдела должен быть положительным")
  private Short departmentId;
}
