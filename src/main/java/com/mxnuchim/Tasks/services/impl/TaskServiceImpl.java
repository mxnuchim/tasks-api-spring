package com.mxnuchim.Tasks.services.impl;

import com.mxnuchim.Tasks.domain.entities.Task;
import com.mxnuchim.Tasks.domain.entities.TaskList;
import com.mxnuchim.Tasks.domain.entities.TaskPriority;
import com.mxnuchim.Tasks.domain.entities.TaskStatus;
import com.mxnuchim.Tasks.repositories.TaskListRepository;
import com.mxnuchim.Tasks.repositories.TaskRepository;
import com.mxnuchim.Tasks.services.TaskService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    public TaskServiceImpl(TaskRepository taskRepository, TaskListRepository taskListRepository) {
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<Task> listTasks(UUID taskListId) {
        if (!taskListRepository.existsById(taskListId)) {
            throw new EntityNotFoundException("Task List not found"); // Will trigger 404 handler
        }

        return taskRepository.findByTaskListId(taskListId);
    }

    @Override
    @Transactional
    public Task createTask(UUID taskListId, Task task) {
        if(null == taskListId){
            throw new IllegalArgumentException("Task list ID is required!");
        }

        if (!taskListRepository.existsById(taskListId)) {
            throw new EntityNotFoundException("Task List not found"); // Will trigger 404 handler
        }

        if(null != task.getId()){
            throw new IllegalArgumentException("Task already has an ID!");
        }

        if(null == task.getTitle() || task.getTitle().isBlank()){
            throw new IllegalArgumentException("Task Title is Required!");
        }

        TaskPriority taskPriority = Optional.ofNullable(task.getPriority()).orElse(TaskPriority.MEDIUM);

        TaskStatus taskStatus = TaskStatus.OPEN;

        TaskList taskList = taskListRepository.findById(taskListId)
                .orElseThrow(() ->
                new EntityNotFoundException("Invalid Task List ID provided!"));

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

    @Override
    public Task getTask(UUID taskListId, UUID taskId) {
        if (null == taskListId || null == taskId) {
            throw new IllegalArgumentException("IDs cannot be null");
        }

        // efficiently fetch the task
        return taskRepository.findByTaskListIdAndId(taskListId, taskId)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));
    }

    @Override
    @Transactional
    public Task updateTask(UUID taskListId, UUID taskId, Task task) {
        // Validation checks
        if (null == taskListId || null == taskId) {
            throw new IllegalArgumentException("Task List ID and Task ID are required");
        }

        if(!Objects.equals(taskId, task.getId())){
            throw new IllegalArgumentException("Task IDs do not match!");
        }

        if(null == task.getPriority()){
            throw new IllegalArgumentException("Task must have a valid Priority");
        }
        if(null == task.getStatus()){
            throw new IllegalArgumentException("Task must have a valid Status");
        }
        Task existingTask = taskRepository.findByTaskListIdAndId(taskListId, taskId)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));

        if(null != task.getTitle() && !task.getTitle().isBlank()) {
            existingTask.setTitle(task.getTitle());
        }

        if(null != task.getDescription()) {
            existingTask.setDescription(task.getDescription());
        }

        if(null != task.getDueDate()) {
            existingTask.setDueDate(task.getDueDate());
        }

        if(null != task.getPriority()) {
            existingTask.setPriority(task.getPriority());
        }

        if(null != task.getStatus()) {
            existingTask.setStatus(task.getStatus());
        }

        existingTask.setUpdated(LocalDateTime.now());

        return taskRepository.save(existingTask);
    }


    @Override
    @Transactional
    public void deleteTask(UUID taskListId, UUID taskId) {
        taskRepository.deleteTaskByTaskListIdAndId(taskListId, taskId);
    }
}
