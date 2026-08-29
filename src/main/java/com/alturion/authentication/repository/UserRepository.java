package com.alturion.authentication.repository;

import com.alturion.authentication.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByUsername(String username);

	Optional<User> findByEmailId(String emailId);

	boolean existsByUsername(String username);

	boolean existsByEmailId(String emailId);
}
