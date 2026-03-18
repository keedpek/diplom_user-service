package com.example.user_service.repository.specifications;

import com.example.user_service.entity.UserProfile;
import org.springframework.data.jpa.domain.Specification;

public class UserProfileSpecifications {

  public static Specification<UserProfile> hasDepartmentId(Short departmentId) {
    if (departmentId == null) {
      return null;
    }
    return (root, query, cb) -> cb.equal(root.get("department").get("id"), departmentId);
  }

  public static Specification<UserProfile> search(String search) {
    if (search == null || search.isBlank()) {
      return null;
    }
    String like = "%" + search.trim().toLowerCase() + "%";
    return (root, query, cb) -> cb.or(
            cb.like(cb.lower(root.get("firstName")), like),
            cb.like(cb.lower(root.get("lastName")), like),
            cb.like(cb.lower(root.get("phone")), like),
            cb.like(cb.lower(root.get("position")), like)
    );
  }
}

