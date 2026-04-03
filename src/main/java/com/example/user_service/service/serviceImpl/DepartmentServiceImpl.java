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
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

  private final DepartmentRepository departmentRepository;
  private final UserProfileRepository userProfileRepository;
  private final UserProfileMapper userProfileMapper;
  private final DepartmentMapper departmentMapper;

  @Override
  public Page<DepartmentDto> getAll(Pageable pageable) {
    log.debug("Получение списка отделов");
    return departmentRepository.findAll(pageable).map(departmentMapper::toDto);
  }

  @Override
  public DepartmentDto getById(Short id) {
    log.debug("Получение отдела: id={}", id);
    return departmentMapper.toDto(getByIdOrThrow(id));
  }

  @Override
  @Transactional
  public DepartmentDto create(DepartmentDto departmentDto) {
    log.info("Создание отдела: name={}", departmentDto.getName());
    if (departmentRepository.existsByNameIgnoreCase(departmentDto.getName())) {
      log.warn("Отдел уже существует: name={}", departmentDto.getName());
      throw new AlreadyExistsException("Отдел с таким названием уже существует");
    }
    Department department = departmentMapper.toEntity(departmentDto);
    Department savedDepartment = departmentRepository.save(department);
    log.info("Отдел создан: name={}", savedDepartment.getName());
    return departmentMapper.toDto(savedDepartment);
  }

  @Override
  @Transactional
  public DepartmentDto update(Short id, DepartmentDto departmentDto) {
    log.info("Обновление отдела: id={}", id);

    Department department = getByIdOrThrow(id);

    if (departmentDto.getName() != null && !departmentDto.getName().equalsIgnoreCase(department.getName())
            && departmentRepository.existsByNameIgnoreCase(departmentDto.getName())) {
      throw new AlreadyExistsException("Отдел с таким названием уже существует");
    }

    if (departmentDto.getName() != null) {
      log.info("Изменение названия отдела: id={}, name={}", id, departmentDto.getName());
      department.setName(departmentDto.getName());
    }
    if (departmentDto.getDescription() != null) {
      log.info("Изменение описания отдела: id={}, name={}", id, departmentDto.getDescription());
      department.setDescription(departmentDto.getDescription());
    }

    log.info("Отдел обновлен: id={}", id);
    return departmentMapper.toDto(department);
  }

  @Override
  @Transactional
  public void delete(Short id) {
    log.info("Удаление отдела: id={}", id);
    departmentRepository.deleteById(id);
    log.info("Отдел удален: id={}", id);
  }

  @Override
  @Transactional
  public Page<UserResponseDto> getUsers(Short departmentId, Pageable pageable, String search) {
    log.debug("Получение пользователей отдела: departmentId={}, search={}", departmentId, search);
    getByIdOrThrow(departmentId);

    Specification<UserProfile> spec = Specification.unrestricted();
    spec = spec.and(UserProfileSpecifications.hasDepartmentId(departmentId));
    if (search != null && !search.isEmpty()) {
      spec = spec.and(UserProfileSpecifications.search(search));
    }
    return userProfileRepository.findAll(spec, pageable).map(userProfileMapper::toDto);
  }

  private Department getByIdOrThrow(Short id) {
    return departmentRepository
            .findById(id)
            .orElseThrow(() -> new NotFoundException("Отдел не найден"));
  }
}

