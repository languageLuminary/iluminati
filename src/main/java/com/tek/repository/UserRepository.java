package com.tek.repository;

import com.tek.entity.User;
import com.tek.entity.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

  Optional <User> findByUserEmail(String userEmail);

    long countByRole(Role role);
}
