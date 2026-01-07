package com.example.taskmanager.dto.task;

import com.example.taskmanager.enums.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
@Data
public class CreateTaskRequest {

	@NotBlank
	@Size(min = 3, max = 100)
	public String title;

	@Size(max = 500)
	public String description;

	public Priority priority;
	public LocalDate dueDate;
	public Long assignedTo;
}
