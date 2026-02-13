package com.app.todoapp.service;
import com.app.todoapp.Repository.TaskRepository;
import com.app.todoapp.Model.Task;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServicesTodo {


    private final TaskRepository taskrepository;
    public ServicesTodo(TaskRepository taskrepository) {
        this.taskrepository = taskrepository;
    }
    public List<Task> getAllTasks() {
        return taskrepository.findAll();

    }
    public void createTask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskrepository.save(task);
    }

    public void deleteTask(Long id) {
        taskrepository.deleteById(id);
    }

    public void toggleTask(Long id) {
        Task task = taskrepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task id"));
        task.setCompleted(!task.isCompleted());
        taskrepository.save(task);

    }
}
