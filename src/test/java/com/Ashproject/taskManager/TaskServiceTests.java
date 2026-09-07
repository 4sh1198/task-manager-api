package com.Ashproject.taskManager;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Ashproject.taskManager.service.TaskService;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTests {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService service;

    @Test
    void getAllTasksReturnsAllTasks(){
        Task task1 = new Task("Grocery", "Buy milk from the shop", false, null);
        Task task2 = new Task("Dog", "Walk dog around the park", false, null);

        when(repository.findAll()).thenReturn(List.of(task1, task2));

        List<Task> result = service.getAllTasks();

        assertEquals(2, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void getTaskByIdReturnsTask() {
        Task task1 = new Task("Grocery", "Buy milk from the shop", false, null);

        when(repository.findById(99)).thenReturn(Optional.of(task1));

        Task result = service.getTaskById(99);

        assertEquals("Grocery", result.getTitle());
    }

    @Test
    void taskNotFoundThrowsException(){
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> service.getTaskById(99));
    }

    @Test
    void createTaskSavesAndReturnsTask() {
        Task task1 = new Task("Grocery", "Buy milk from the shop", false, null);

        when(repository.save(task1)).thenReturn(task1);

        Task result = service.createTask(task1);

        assertEquals("Grocery", result.getTitle());
        verify(repository, times(1)).save(task1);
    }

    @Test
    void deleteTaskThrowsExceptionWhenTaskNotFound() {
        when(repository.existsById(99)).thenReturn(false);

        assertThrows(TaskNotFoundException.class, () -> service.deleteTask(99));
        verify(repository, never()).deleteById(any());
    }
}
