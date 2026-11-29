package io.github.huimad13_nnh.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import io.github.huimad13_nnh.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByUsername(String username);

	boolean existsByUsername(String username);

	Page<User> findByUsernameContainingOrFullnameContaining(String username, String fullname, Pageable pageable);
}
