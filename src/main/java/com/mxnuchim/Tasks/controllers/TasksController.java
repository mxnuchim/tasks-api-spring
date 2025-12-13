package com.mxnuchim.Tasks.controllers;

import com.mxnuchim.Tasks.domain.dto.TaskDto;
import com.mxnuchim.Tasks.domain.entities.Task;
import com.mxnuchim.Tasks.domain.responses.ApiResponse;
import com.mxnuchim.Tasks.mappers.TaskMapper;
import com.mxnuchim.Tasks.services.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/task-lists/{task_list_id}/tasks")
public class TasksController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TasksController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @GetMapping
    public ApiResponse<List<TaskDto>> listTasks(@PathVariable("task_list_id") UUID taskListId){
        List<TaskDto> result = taskService.listTasks(taskListId)
                .stream()
                .map(taskMapper::toDto)
                .toList();

        return ApiResponse.success("Tasks fetched successfully!", result);
    }

    @PostMapping
    public ApiResponse<TaskDto> createTask(
            @PathVariable("task_list_id") UUID taskListId,
            @RequestBody TaskDto taskDto
    ){

        Task createdTask = taskService.createTask(
                taskListId,
                taskMapper.fromDto(taskDto)
        );


        TaskDto result = taskMapper.toDto(createdTask);

        return ApiResponse.success("Task Created Successfully!", result);

    };
}
