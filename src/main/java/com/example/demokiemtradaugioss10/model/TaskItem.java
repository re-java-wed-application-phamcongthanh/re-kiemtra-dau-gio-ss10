package com.example.demokiemtradaugioss10.model;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.UUID;

public class TaskItem {
    private String id;

    @NotBlank(message = "Ten cong viec khong duoc de trong")
    @Size(min = 5, message = "Do dai toi thieu 5 ky tu")
    private String title;

    @NotNull(message = "Bat buoc phai nhap ngay hoan thanh")
    @Future(message = "phai la mot ngay o tuong lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deadline;

    @Pattern(regexp = "^(HIGH|MEDIUM|LOW)$", message = "Chỉ nhận HIGH, MEDIUM, hoặc LOW")
    private  String priority;

    public TaskItem(){
        this.id = UUID.randomUUID().toString();
    }

    public TaskItem(String title, LocalDate deadline, String priority) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
