package com.example.user_service.repository;

import com.example.user_service.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Short> {
  boolean existsByNameIgnoreCase(String name);
}

