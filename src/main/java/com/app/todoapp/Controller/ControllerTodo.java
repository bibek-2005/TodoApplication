package com.app.todoapp.Controller;
import com.app.todoapp.Model.Task;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.app.todoapp.service.ServicesTodo;

import java.util.List;

@Controller
//@RequestMapping("/task")
public class ControllerTodo {

    private final ServicesTodo services;

    public ControllerTodo(ServicesTodo services) {
        this.services = services;
    }

    @GetMapping
    public String getTask(Model model){
        List<Task> tasks = services.getAllTasks();
        model.addAttribute("tasks", tasks);
        return "tasks";
    }
    @PostMapping
    public String createTask(@RequestParam String title){
        services.createTask(title);
        return "redirect:/";
    }
    @GetMapping("/{id}/delete")
    public String getTask(@PathVariable Long id){
       services.deleteTask(id);
        return "redirect:/";
    }
    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id){
        services.toggleTask(id);
        return "redirect:/";
    }
}

