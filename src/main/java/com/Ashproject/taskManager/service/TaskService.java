package com.Ashproject.taskManager.service;

import com.Ashproject.taskManager.Task;
import com.Ashproject.taskManager.TaskNotFoundException;
import com.Ashproject.taskManager.TaskRepository;
import com.Ashproject.taskManager.controller.TaskController;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks(){
        return repository.findAll();
    }

    public Task getTaskById(int id){
        return repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task createTask(Task task){
        return repository.save(task);

    }

    public Task updateTask(int id, Task updatedTask){
        Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setCompleted(updatedTask.isCompleted());
        task.setDeadline(updatedTask.getDeadline());

        return repository.save(task);
    }

    public void deleteTask(int id){
        if (!repository.existsById(id)){
            throw new TaskNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
