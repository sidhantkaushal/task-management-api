package com.example.taskmanager.service;

import com.example.taskmanager.dto.task.CreateTaskRequest;
import com.example.taskmanager.dto.task.UpdateTaskRequest;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.User;
import com.example.taskmanager.enums.Priority;
import com.example.taskmanager.enums.Status;
import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

	private final TaskRepository repository;
	private final UserRepository userRepository;

	public TaskService(TaskRepository repository, UserRepository userRepository) {
		this.repository = repository;
		this.userRepository = userRepository;
	}

	// ✅ CREATE TASK
	public Task create(CreateTaskRequest request) {

		Task task = new Task();
		task.setTitle(request.title);
		task.setDescription(request.description);
		task.setPriority(
				request.priority != null ? request.priority : Priority.MEDIUM
		);
		task.setStatus(Status.TODO);
		task.setDueDate(request.dueDate);

		if (request.assignedTo != null) {
			User user = userRepository.findById(request.assignedTo)
					.orElseThrow(() -> new ResourceNotFoundException("User not found"));
			task.setAssignedTo(user);
		}

		return repository.save(task); // ✅ ENTITY ONLY
	}

	public Page<Task> getAll(Pageable pageable) {
		return repository.findAll(pageable);
	}

	public Task getById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Task not found"));
	}

	// ✅ UPDATE TASK
	public Task update(Long id, UpdateTaskRequest updated) {

		Task task = getById(id);

		if (updated.title != null)
			task.setTitle(updated.title);

		if (updated.description != null)
			task.setDescription(updated.description);

		if (updated.priority != null)
			task.setPriority(updated.priority);

		if (updated.dueDate != null)
			task.setDueDate(updated.dueDate);

		if (updated.assignedTo != null) {
			User user = userRepository.findById(updated.assignedTo)
					.orElseThrow(() -> new ResourceNotFoundException("User not found"));
			task.setAssignedTo(user);
		}

		return repository.save(task);
	}

	// ✅ UPDATE STATUS
	public Task updateStatus(Long id, Status status) {
		Task task = getById(id);
		task.setStatus(status);
		return repository.save(task);
	}

	public void delete(Long id) {
		repository.delete(getById(id));
	}
}
