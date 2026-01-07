package com.example.taskmanager.dto.task;

import com.example.taskmanager.enums.Status;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateTaskStatusRequest {

	@NotNull(message = "Status is required")
	public Status status;
}
