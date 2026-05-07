package com.example.demokiemtradaugioss10.service;

import com.example.demokiemtradaugioss10.model.TaskItem;
import com.example.demokiemtradaugioss10.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public List<TaskItem> getAllTasks(){
        return taskRepository.findAll();
    }

    public void addTask(TaskItem task){
        taskRepository.save(task);
    }
}
