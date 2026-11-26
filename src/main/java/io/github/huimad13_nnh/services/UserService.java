package io.github.huimad13_nnh.services;

import java.util.Optional;

import io.github.huimad13_nnh.entity.User;

public interface UserService {
	boolean existsByUsername(String username);

	User register(String username, String password, String fullname);

	Optional<User> login(String username, String password);
}
