package com.example.taskmanager.controller;

import com.example.taskmanager.dto.task.CreateTaskRequest;
import com.example.taskmanager.dto.task.UpdateTaskRequest;
import com.example.taskmanager.dto.task.UpdateTaskStatusRequest;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	private final TaskService service;

	public TaskController(TaskService service) {
		this.service = service;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Task create(@Valid @RequestBody CreateTaskRequest request) {
		return service.create(request);
	}

	@GetMapping
	public Page<Task> list(Pageable pageable) {
		return service.getAll(pageable);
	}

	@GetMapping("/{id}")
	public Task get(@PathVariable Long id) {
		return service.getById(id);
	}

	@PutMapping("/{id}")
	public Task update(@PathVariable Long id,
	                   @Valid @RequestBody UpdateTaskRequest request) {
		return service.update(id, request);
	}

	@PatchMapping("/{id}/status")
	public Task updateStatus(@PathVariable Long id,
	                         @RequestBody UpdateTaskStatusRequest request) {
		return service.updateStatus(id, request.status);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		service.delete(id);
	}
}

