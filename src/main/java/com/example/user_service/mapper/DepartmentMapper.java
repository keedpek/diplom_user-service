package com.example.user_service.mapper;

import com.example.user_service.DTO.DepartmentDto;
import com.example.user_service.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring")
public interface DepartmentMapper {
  @Mapping(target = "id", ignore = true)
  Department toEntity(DepartmentDto dto);

  DepartmentDto toDto(Department entity);
}
