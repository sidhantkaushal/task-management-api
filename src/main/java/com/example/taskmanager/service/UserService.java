package com.example.taskmanager.service;

import com.example.taskmanager.dto.user.CreateUserRequest;
import com.example.taskmanager.entity.User;
import com.example.taskmanager.exception.ConflictException;
import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

	private final UserRepository repository;

	public UserService(UserRepository repository) {
		this.repository = repository;
	}

	// ✅ CREATE USER
	public User create(CreateUserRequest request) {

		if (repository.existsByEmail(request.email)) {
			throw new ConflictException("Email already exists");
		}

		User user = new User();
		user.setName(request.name);
		user.setEmail(request.email);

		return repository.save(user); // ✅ ENTITY ONLY
	}

	public Page<User> getAll(Pageable pageable) {
		return repository.findAll(pageable);
	}

	public User getById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
	}
}
