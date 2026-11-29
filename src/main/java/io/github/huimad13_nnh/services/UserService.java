package io.github.huimad13_nnh.services;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import io.github.huimad13_nnh.entity.User;

public interface UserService {
	boolean existsByUsername(String username);

	User register(String username, String password, String fullname);

	Optional<User> login(String username, String password);

	Page<User> findAll(Pageable pageable);

	Page<User> search(String keyword, Pageable pageable);

	Optional<User> findById(Long id);

	User save(User user);

	void deleteById(Long id);
}
