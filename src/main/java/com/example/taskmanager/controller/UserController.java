package com.example.taskmanager.controller;

import com.example.taskmanager.dto.user.CreateUserRequest;
import com.example.taskmanager.entity.User;
import com.example.taskmanager.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService service;

	public UserController(UserService service) {
		this.service = service;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public User create(@Valid @RequestBody CreateUserRequest request) {
		return service.create(request);
	}

	@GetMapping
	public Page<User> list(Pageable pageable) {
		return service.getAll(pageable);
	}

	@GetMapping("/{id}")
	public User get(@PathVariable Long id) {
		return service.getById(id);
	}
}
