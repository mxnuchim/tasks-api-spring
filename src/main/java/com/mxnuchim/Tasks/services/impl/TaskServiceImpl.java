package com.mxnuchim.Tasks.services.impl;

import com.mxnuchim.Tasks.domain.entities.Task;
import com.mxnuchim.Tasks.domain.entities.TaskList;
import com.mxnuchim.Tasks.domain.entities.TaskPriority;
import com.mxnuchim.Tasks.domain.entities.TaskStatus;
import com.mxnuchim.Tasks.domain.responses.ApiResponse;
import com.mxnuchim.Tasks.repositories.TaskListRepository;
import com.mxnuchim.Tasks.repositories.TaskRepository;
import com.mxnuchim.Tasks.services.TaskService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    public TaskServiceImpl(TaskRepository taskRepository, TaskListRepository taskListRepository) {
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<Task> listTasks(UUID taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    @Override
    public Task createTask(UUID taskListId, Task task) {
        if(null == taskListId){
            throw new RuntimeException("Task list ID is required!");
        }

        if(null != task.getId()){
            throw new RuntimeException("Task already has an ID!");
        }

        if(null == task.getTitle() || task.getTitle().isBlank()){
            throw new RuntimeException("Task Title is Required!");
        }

        TaskPriority taskPriority = Optional.ofNullable(task.getPriority()).orElse(TaskPriority.MEDIUM);

        TaskStatus taskStatus = TaskStatus.OPEN;

        TaskList taskList = taskListRepository.findById(taskListId)
                .orElseThrow(() ->
                new RuntimeException("Invalid Task List ID provided!"));

        LocalDateTime now = LocalDateTime.now();

        Task taskToSave = new Task(
                null,
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                taskStatus,
                taskPriority,
                taskList,
                now,
                now
        );

        return taskRepository.save(taskToSave);
    }
}
