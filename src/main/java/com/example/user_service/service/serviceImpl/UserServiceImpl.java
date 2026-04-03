package com.example.user_service.service.serviceImpl;

import com.example.user_service.DTO.user.UserCreateDto;
import com.example.user_service.DTO.user.UserResponseDto;
import com.example.user_service.DTO.user.UserUpdateDto;
import com.example.user_service.entity.Department;
import com.example.user_service.entity.UserProfile;
import com.example.user_service.exceptions.AlreadyExistsException;
import com.example.user_service.exceptions.NotFoundException;
import com.example.user_service.mapper.UserProfileMapper;
import com.example.user_service.repository.DepartmentRepository;
import com.example.user_service.repository.UserProfileRepository;
import com.example.user_service.repository.specifications.UserProfileSpecifications;
import com.example.user_service.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

  private final UserProfileRepository userProfileRepository;
  private final DepartmentRepository departmentRepository;
  @Qualifier("userProfileMapper")
  private final UserProfileMapper mapper;

  @Override
  public UserResponseDto getById(UUID userId) {
    log.debug("Получение профиля пользователя: userId={}", userId);
    return mapper.toDto(getByUserIdOrThrow(userId));
  }

  @Override
  public Page<UserResponseDto> getAll(Pageable pageable, Short departmentId, String search) {
    log.debug("Получение списка пользователей: departmentId={}, search={}", departmentId, search);

    Specification<UserProfile> specification = Specification.unrestricted();
    if (departmentId != null) {
      specification = specification.and(UserProfileSpecifications.hasDepartmentId(departmentId));
    }
    if (search != null && !search.isEmpty()) {
      specification = specification.and(UserProfileSpecifications.search(search));
    }

    return userProfileRepository.findAll(specification, pageable).map(mapper::toDto);
  }

  @Override
  @Transactional
  public UserResponseDto create(UserCreateDto userDto) {
    log.info("Создание профиля пользователя: userId={}", userDto.getUserId());

    if (userProfileRepository.existsByUserId(userDto.getUserId())) {
      log.warn("Профиль уже существует: userId={}", userDto.getUserId());
      throw new AlreadyExistsException("Профиль для этого пользователя уже существует");
    }

    UserProfile profile = mapper.toEntity(userDto);

    if (userDto.getDepartmentId() != null) {
      Department department = departmentRepository.findById(userDto.getDepartmentId())
              .orElseThrow(() -> new NotFoundException("Отдел не найден"));
      profile.setDepartment(department);
    }

    profile.setCreatedAt(LocalDateTime.now());
    profile.setUpdatedAt(LocalDateTime.now());

    UserProfile savedProfile = userProfileRepository.save(profile);
    log.info("Профиль создан: id={}, userId={}", savedProfile.getId(), savedProfile.getUserId());
    return mapper.toDto(savedProfile);
  }

  @Override
  @Transactional
  public UserResponseDto update(UUID userId, UserUpdateDto userDto) {
    log.info("Обновление профиля: userId={}", userId);
    UserProfile profile = getByUserIdOrThrow(userId);
    applyUpdate(profile, userDto);
    log.info("Профиль обновлен успешно: userId={}", userId);
    return mapper.toDto(profile);
  }

  @Override
  @Transactional
  public void delete(UUID userId) {
    log.info("Удаление профиля: userId={}", userId);
    UserProfile profile = getByUserIdOrThrow(userId);
    userProfileRepository.delete(profile);
    log.info("Профиль удален успешно: userId={}", userId);
  }

  private UserProfile getByUserIdOrThrow(UUID userId) {
    return userProfileRepository
            .findByUserId(userId)
            .orElseThrow(() -> new NotFoundException("Пользователь не найден"));
  }

  private void applyUpdate(UserProfile profile, UserUpdateDto userDto) {
    if (userDto.getFirstName() != null) {
      log.info("Изменение имени профиля: userId={}", profile.getUserId());
      profile.setFirstName(userDto.getFirstName());
    }
    if (userDto.getLastName() != null) {
      log.info("Изменение фамилии профиля: userId={}", profile.getUserId());
      profile.setLastName(userDto.getLastName());
    }
    if (userDto.getPhone() != null) {
      log.info("Изменение телефона профиля: userId={}", profile.getUserId());
      profile.setPhone(userDto.getPhone());
    }
    if (userDto.getPosition() != null) {
      log.info("Изменение позиции профиля: userId={}", profile.getUserId());
      profile.setPosition(userDto.getPosition());
    }

    if (userDto.getDepartmentId() != null) {
      log.info("Изменение отдела профиля: userId={}", profile.getUserId());
      Department department = departmentRepository.findById(userDto.getDepartmentId())
              .orElseThrow(() -> new NotFoundException("Отдел не найден"));
      profile.setDepartment(department);
    }

    profile.setUpdatedAt(LocalDateTime.now());
  }
}
