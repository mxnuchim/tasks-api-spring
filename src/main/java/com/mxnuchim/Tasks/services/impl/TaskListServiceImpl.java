package com.mxnuchim.Tasks.services.impl;

 import com.mxnuchim.Tasks.domain.entities.TaskList;
 import com.mxnuchim.Tasks.repositories.TaskListRepository;
import com.mxnuchim.Tasks.services.TaskListService;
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
    @Transactional
    public TaskList createTaskList(TaskList taskList) {
        if(null != taskList.getId()){
            throw new IllegalArgumentException("Task List already has an ID!");
        }

        if(null == taskList.getTitle() || taskList.getTitle().isBlank()){
            throw new IllegalArgumentException("Title must be included in request body");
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
    public TaskList getTaskList(UUID id) {

        return taskListRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task List not found"));
    }

    @Override
    @Transactional
    public TaskList updateTaskList(UUID taskListId, TaskList taskList) {
       if(null == taskList.getId()){
           throw new IllegalArgumentException("Task List must have an ID");
       }

       if(!Objects.equals(taskList.getId(), taskListId)){
           throw new IllegalArgumentException("Changing task list ID is not permitted");
       }

       TaskList foundTaskList = taskListRepository.findById(taskListId)
               .orElseThrow(()-> new EntityNotFoundException("Task List not found!"));

        foundTaskList.setTitle(taskList.getTitle());
        foundTaskList.setDescription(taskList.getDescription());
        foundTaskList.setUpdated(LocalDateTime.now());

        return taskListRepository.save(foundTaskList);
    }

    @Override
    @Transactional
    public void deleteTaskList(UUID taskListId) {
        taskListRepository.deleteById(taskListId);
    }
}
