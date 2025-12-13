package com.mxnuchim.Tasks.controllers;

import com.mxnuchim.Tasks.domain.dto.TaskDto;
import com.mxnuchim.Tasks.domain.entities.Task;
import com.mxnuchim.Tasks.domain.responses.ApiResponse;
import com.mxnuchim.Tasks.mappers.TaskMapper;
import com.mxnuchim.Tasks.services.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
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

    @GetMapping(path = "/{task_id}")
    public ApiResponse<TaskDto> getTask(
            @PathVariable("task_list_id") UUID taskListId,
            @PathVariable("task_id") UUID taskId
    ){
        Task task = taskService.getTask(taskListId, taskId);

        TaskDto taskDto = taskMapper.toDto(task);

        return ApiResponse.success("Task retrieved successfully!",taskDto);
    }

    @PatchMapping(path = "/{task_id}")
    public ApiResponse<TaskDto> updateTask(
            @PathVariable("task_list_id") UUID taskListId,
            @PathVariable("task_id") UUID taskId,
            @RequestBody TaskDto taskDto
    ){
        Task taskUpdateData = taskMapper.fromDto(taskDto);
        Task updatedTask = taskService.updateTask(taskListId, taskId, taskUpdateData);
        TaskDto result = taskMapper.toDto(updatedTask);

        return ApiResponse.success("Task updated successfully!", result);
    }

    @DeleteMapping(path = "/{task_id}")
    public ApiResponse<Void> deleteTask(
            @PathVariable("task_list_id") UUID taskListId,
            @PathVariable("task_id") UUID taskId
    ){
        taskService.deleteTask(taskListId, taskId);

        return ApiResponse.success("Task Deleted Successfully!", null);
    }
}
