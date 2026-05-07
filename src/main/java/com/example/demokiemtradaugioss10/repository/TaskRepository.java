package com.example.demokiemtradaugioss10.repository;

import com.example.demokiemtradaugioss10.model.TaskItem;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private final List<TaskItem> taskItemList = new ArrayList<>();

    public TaskRepository(){
        taskItemList.add(new TaskItem("Hoan Thanh Bai Tap", LocalDate.now().plusDays(3),"HIGH"));
        taskItemList.add(new TaskItem("Thiết kế giao diện Frontend", LocalDate.now().plusDays(5), "MEDIUM"));
    }

    public List<TaskItem> findAll(){
        return taskItemList;
    }

    public void save(TaskItem task){
        taskItemList.add(task);
    }
}
