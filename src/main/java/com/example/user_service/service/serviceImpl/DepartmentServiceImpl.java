package com.example.user_service.service.serviceImpl;

import com.example.user_service.DTO.DepartmentDto;
import com.example.user_service.DTO.user.UserResponseDto;
import com.example.user_service.entity.Department;
import com.example.user_service.entity.UserProfile;
import com.example.user_service.exceptions.AlreadyExistsException;
import com.example.user_service.exceptions.NotFoundException;
import com.example.user_service.mapper.DepartmentMapper;
import com.example.user_service.mapper.UserProfileMapper;
import com.example.user_service.repository.DepartmentRepository;
import com.example.user_service.repository.UserProfileRepository;
import com.example.user_service.repository.specifications.UserProfileSpecifications;
import com.example.user_service.service.DepartmentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

  private final DepartmentRepository departmentRepository;
  private final UserProfileRepository userProfileRepository;
  private final UserProfileMapper userProfileMapper;
  private final DepartmentMapper departmentMapper;

  @Override
  public Page<DepartmentDto> getAll(Pageable pageable) {
    return departmentRepository.findAll(pageable).map(departmentMapper::toDto);
  }

  @Override
  public DepartmentDto getById(Short id) {
    return departmentMapper.toDto(getByIdOrThrow(id));
  }

  @Override
  @Transactional
  public DepartmentDto create(DepartmentDto departmentDto) {
    if (departmentRepository.existsByNameIgnoreCase(departmentDto.getName())) {
      throw new AlreadyExistsException("Отдел с таким названием уже существует");
    }
    Department department = departmentMapper.toEntity(departmentDto);
    return departmentMapper.toDto(departmentRepository.save(department));
  }

  @Override
  @Transactional
  public DepartmentDto update(Short id, DepartmentDto departmentDto) {
    Department department = getByIdOrThrow(id);

    if (departmentDto.getName() != null && !departmentDto.getName().equalsIgnoreCase(department.getName())
            && departmentRepository.existsByNameIgnoreCase(departmentDto.getName())) {
      throw new AlreadyExistsException("Отдел с таким названием уже существует");
    }

    if (departmentDto.getName() != null) {
      department.setName(departmentDto.getName());
    }
    if (departmentDto.getDescription() != null) {
      department.setDescription(departmentDto.getDescription());
    }

    return departmentMapper.toDto(department);
  }

  @Override
  @Transactional
  public void delete(Short id) {
    departmentRepository.deleteById(id);
  }

  @Override
  @Transactional
  public Page<UserResponseDto> getUsers(Short departmentId, Pageable pageable, String search) {
    getByIdOrThrow(departmentId);

    Specification<UserProfile> spec = Specification.where(UserProfileSpecifications.hasDepartmentId(departmentId))
            .and(UserProfileSpecifications.search(search));

    return userProfileRepository.findAll(spec, pageable).map(userProfileMapper::toDto);
  }

  private Department getByIdOrThrow(Short id) {
    return departmentRepository
            .findById(id)
            .orElseThrow(() -> new NotFoundException("Отдел не найден"));
  }
}

