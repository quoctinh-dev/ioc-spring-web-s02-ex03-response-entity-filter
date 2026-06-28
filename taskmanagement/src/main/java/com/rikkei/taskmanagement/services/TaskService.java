package com.rikkei.taskmanagement.services;


import com.rikkei.taskmanagement.models.Task;
import com.rikkei.taskmanagement.repositories.TaskRepository;
import com.rikkei.taskmanagement.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository ;
    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }


    public List<Task> findAllTasks()
    {
        return taskRepository.getTasks();
    }

}
