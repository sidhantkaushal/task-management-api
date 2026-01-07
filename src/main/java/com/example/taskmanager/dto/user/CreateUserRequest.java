package com.example.taskmanager.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateUserRequest {

	@NotBlank(message = "Name is required")
	@Size(min = 2, message = "Name must be at least 2 characters")
	public String name;

	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	public String email;
}
