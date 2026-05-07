package com.example.demokiemtradaugioss10.controller;
import org.springframework.validation.BindingResult;
import com.example.demokiemtradaugioss10.model.TaskItem;
import com.example.demokiemtradaugioss10.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping
    public String showTaskList(Model model){
        model.addAttribute("tasks",taskService.getAllTasks());
        return "task-list";
    }

    @GetMapping("/new")
    public String showTaskForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    // Xử lý lưu dữ liệu và kiểm tra validation
    @PostMapping
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            // Nếu có lỗi, trả về form và giữ nguyên dữ liệu đã nhập
            return "task-form";
        }

        taskService.addTask(taskItem);
        // Redirect về danh sách để tránh lỗi Duplicate Submit Form khi f5
        return "redirect:/tasks";
    }
}
