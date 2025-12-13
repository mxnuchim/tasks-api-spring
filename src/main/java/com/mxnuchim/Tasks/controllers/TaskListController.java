package com.mxnuchim.Tasks.controllers;

import com.mxnuchim.Tasks.domain.dto.TaskDto;
import com.mxnuchim.Tasks.domain.dto.TaskListDto;
import com.mxnuchim.Tasks.domain.entities.TaskList;
import com.mxnuchim.Tasks.domain.responses.ApiResponse;
import com.mxnuchim.Tasks.mappers.TaskListMapper;
import com.mxnuchim.Tasks.services.TaskListService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/task-lists")
public class TaskListController {

    private final TaskListService taskListService;
    private final TaskListMapper taskListMapper;

    public TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
        this.taskListService = taskListService;
        this.taskListMapper = taskListMapper;
    }

    @GetMapping
    public ApiResponse<List<TaskListDto>> listTaskLists() {
        var result = taskListService.listTaskLists()
                .stream()
                .map(taskListMapper::toDto)
                .toList();

        return ApiResponse.success("Task Lists retrieved successfully", result);
    };

    @PostMapping
    public ApiResponse<TaskListDto> createTaskList(@RequestBody TaskListDto taskListDto){
        TaskList createdTaskList = taskListService.createTaskList(
                taskListMapper.fromDto(taskListDto)
        );

        var result =  taskListMapper.toDto(createdTaskList);

        return ApiResponse.success("Task List Created Successfully!", result);
    };

    @GetMapping(path = "/{task_list_id}")
    public ApiResponse<TaskListDto> getTaskList(@PathVariable("task_list_id") UUID taskListId){
        // Will throw 404 if not found
        TaskList taskList = taskListService.getTaskList(taskListId);
        // Map to DTO
        TaskListDto taskListDto = taskListMapper.toDto(taskList);
        return ApiResponse.success("Task List retrieved successfully", taskListDto);
    }

    @PatchMapping(path = "/{task_list_id}")
    public ApiResponse<TaskListDto> updateTaskList(
            @PathVariable("task_list_id") UUID taskListId,
            @RequestBody TaskListDto taskListDto
    ){
        TaskList updatedTaskList = taskListService.updateTaskList(taskListId, taskListMapper.fromDto(taskListDto));

        return ApiResponse.success("Task List updated successfully", taskListMapper.toDto(updatedTaskList));
    }

    @DeleteMapping(path = "/{task_list_id}")
    public ApiResponse<Void> deleteTaskList(@PathVariable("task_list_id") UUID taskListId){
        taskListService.deleteTaskList(taskListId);

        return ApiResponse.success("Task List Deleted Successfully!", null);
     };
}
