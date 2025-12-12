package com.mxnuchim.Tasks.domain.dto;

import com.mxnuchim.Tasks.domain.entities.TaskPriority;
import com.mxnuchim.Tasks.domain.entities.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority,
        TaskStatus status
) {
}
