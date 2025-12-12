package com.mxnuchim.Tasks.mappers;

import com.mxnuchim.Tasks.domain.dto.TaskDto;
import com.mxnuchim.Tasks.domain.entities.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
