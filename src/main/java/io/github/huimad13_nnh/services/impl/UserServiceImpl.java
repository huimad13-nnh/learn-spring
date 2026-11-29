package io.github.huimad13_nnh.services.impl;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import io.github.huimad13_nnh.entity.User;
import io.github.huimad13_nnh.repository.UserRepository;
import io.github.huimad13_nnh.services.PasswordHasher;
import io.github.huimad13_nnh.services.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public boolean existsByUsername(String username) {
		return userRepository.existsByUsername(username);
	}

	@Override
	public User register(String username, String password, String fullname) {
		User user = new User();
		user.setUsername(username);
		user.setPassword(PasswordHasher.hash(password));
		user.setFullname(fullname);
		return userRepository.save(user);
	}

	@Override
	public Optional<User> login(String username, String password) {
		return userRepository.findByUsername(username).filter(u -> PasswordHasher.matches(password, u.getPassword()));
	}

	@Override
	public Page<User> findAll(Pageable pageable) {
		return userRepository.findAll(pageable);
	}

	@Override
	public Page<User> search(String keyword, Pageable pageable) {
		return userRepository.findByUsernameContainingOrFullnameContaining(keyword, keyword, pageable);
	}

	@Override
	public Optional<User> findById(Long id) {
		return userRepository.findById(id);
	}

	@Override
	public User save(User user) {
		return userRepository.save(user);
	}

	@Override
	public void deleteById(Long id) {
		userRepository.deleteById(id);
	}
}
