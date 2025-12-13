package com.mxnuchim.Tasks.services.impl;

 import com.mxnuchim.Tasks.domain.entities.TaskList;
 import com.mxnuchim.Tasks.repositories.TaskListRepository;
import com.mxnuchim.Tasks.services.TaskListService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskListServiceImpl implements TaskListService {

    private final TaskListRepository taskListRepository;

    public TaskListServiceImpl(TaskListRepository taskListRepository) {
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<TaskList> listTaskLists() {
        return taskListRepository.findAll();
    }

    @Override
    public TaskList createTaskList(TaskList taskList) {
        if(null != taskList.getId()){
            throw new RuntimeException("Task List already has an ID!");
        }

        if(null == taskList.getTitle() || taskList.getTitle().isBlank()){
            throw new RuntimeException("Title must be included in request body");
        }

        LocalDateTime now = LocalDateTime.now();

        return taskListRepository.save(new TaskList(
                null,
                taskList.getTitle(),
                taskList.getDescription(),
                null,
                now,
                now
        ));
    }

    @Override
    public Optional<TaskList> getTaskList(UUID id) {
        return taskListRepository.findById(id);
    }

    @Override
    public TaskList updateTaskList(UUID taskListId, TaskList taskList) {
        System.out.println("Task List ID -->> "+ taskListId);
       if(null == taskList.getId()){
           throw new RuntimeException("Task List must have an ID");
       }

       if(!Objects.equals(taskList.getId(), taskListId)){
           throw new RuntimeException("Changing task list ID is not permitted");
       }

       TaskList foundTaskList = taskListRepository.findById(taskListId)
               .orElseThrow(()-> new RuntimeException("Task List not found!"));

        foundTaskList.setTitle(taskList.getTitle());
        foundTaskList.setDescription(taskList.getDescription());
        foundTaskList.setUpdated(LocalDateTime.now());

        return taskListRepository.save(foundTaskList);
    }

    @Override
    public void deleteTaskList(UUID taskListId) {
        taskListRepository.deleteById(taskListId);
    }


}
