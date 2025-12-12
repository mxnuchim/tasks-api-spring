package com.mxnuchim.Tasks.mappers;

import com.mxnuchim.Tasks.domain.dto.TaskListDto;
import com.mxnuchim.Tasks.domain.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
