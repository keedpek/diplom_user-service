package com.example.user_service.service.serviceImpl;

import com.example.user_service.DTO.UserDto;
import com.example.user_service.DTO.UserWithIdDto;
import com.example.user_service.entity.Department;
import com.example.user_service.entity.UserProfile;
import com.example.user_service.exceptions.NotFoundException;
import com.example.user_service.exceptions.AlreadyExistsException;
import com.example.user_service.repository.DepartmentRepository;
import com.example.user_service.repository.UserProfileRepository;
import com.example.user_service.repository.specifications.UserProfileSpecifications;
import com.example.user_service.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

  private final UserProfileRepository userProfileRepository;
  private final DepartmentRepository departmentRepository;

  @Override
  public UserDto getMe(UUID userId) {
    return toDto(getByUserIdOrThrow(userId));
  }

  @Override
  @Transactional
  public UserDto updateMe(UUID userId, UserDto userDto) {
    UserProfile profile = getByUserIdOrThrow(userId);
    applyUpdate(profile, userDto);
    return toDto(userProfileRepository.save(profile));
  }

  @Override
  public UserDto getById(UUID userId) {
    return toDto(getByUserIdOrThrow(userId));
  }

  @Override
  public Page<UserDto> getAll(Pageable pageable, Short departmentId, String search) {
    Specification<UserProfile> specification = Specification.where(UserProfileSpecifications.hasDepartmentId(departmentId))
            .and(UserProfileSpecifications.search(search));

    return userProfileRepository.findAll(specification, pageable).map(this::toDto);
  }

  @Override
  @Transactional
  public UserDto create(UserWithIdDto userDto) {
    if (userProfileRepository.existsByUserId(userDto.getUserId())) {
      throw new AlreadyExistsException("Профиль для этого пользователя уже существует");
    }

    UserProfile profile = new UserProfile();
    profile.setUserId(userDto.getUserId());
    profile.setFirstName(userDto.getFirstName());
    profile.setLastName(userDto.getLastName());
    profile.setPhone(userDto.getPhone());
    profile.setPosition(userDto.getPosition());

    if (userDto.getDepartmentId() != null) {
      Department department = departmentRepository.findById(userDto.getDepartmentId())
              .orElseThrow(() -> new NotFoundException("Отдел не найден"));
      profile.setDepartment(department);
    }

    profile.setCreatedAt(LocalDateTime.now());
    profile.setUpdatedAt(LocalDateTime.now());

    return toDto(userProfileRepository.save(profile));
  }

  @Override
  @Transactional
  public UserDto update(UUID userId, UserDto userDto) {
    UserProfile profile = getByUserIdOrThrow(userId);
    applyUpdate(profile, userDto);
    return toDto(profile);
  }

  @Override
  @Transactional
  public void delete(UUID userId) {
    UserProfile profile = getByUserIdOrThrow(userId);
    userProfileRepository.delete(profile);
  }

  private UserProfile getByUserIdOrThrow(UUID userId) {
    return userProfileRepository
            .findByUserId(userId)
            .orElseThrow(() -> new NotFoundException("Пользователь не найден"));
  }

  private void applyUpdate(UserProfile profile, UserDto userDto) {
    if (userDto.getFirstName() != null) {
      profile.setFirstName(userDto.getFirstName());
    }
    if (userDto.getLastName() != null) {
      profile.setLastName(userDto.getLastName());
    }
    if (userDto.getPhone() != null) {
      profile.setPhone(userDto.getPhone());
    }
    if (userDto.getPosition() != null) {
      profile.setPosition(userDto.getPosition());
    }

    if (userDto.getDepartmentId() != null) {
      Department department = departmentRepository.findById(userDto.getDepartmentId())
              .orElseThrow(() -> new NotFoundException("Отдел не найден"));
      profile.setDepartment(department);
    }

    profile.setUpdatedAt(LocalDateTime.now());
  }

  private UserDto toDto(UserProfile profile) {
    return new UserDto(
            profile.getFirstName(),
            profile.getLastName(),
            profile.getPhone(),
            profile.getPosition(),
            profile.getDepartment().getId()
    );
  }
}
