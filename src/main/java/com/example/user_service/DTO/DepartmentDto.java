package com.example.user_service.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDto {

  @NotBlank(message = "Название отдела обязательно")
  @Size(min = 2, max = 50, message = "Название отдела от 2 до 50 символов")
  private String name;

  @Size(max = 500, message = "Описание не длиннее 500 символов")
  private String description;
}
