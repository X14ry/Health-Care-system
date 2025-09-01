package com.HealthCare.System.repository;

import com.HealthCare.System.model.User;
import com.HealthCare.System.model.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    long countByRole(Role role);
    List<User> findByRoleIn(Set<Role> roles);
    List<User> findByRoleInAndIsOnlineTrue(Set<Role> roles);
    List<User> findByRole(Role role);

    Optional<User> findByEmail(String email);
}