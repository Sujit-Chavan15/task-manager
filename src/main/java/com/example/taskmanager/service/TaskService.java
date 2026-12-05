
package com.example.taskmanager.service;

import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.entity.Task;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;
import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.dto.TaskResponse;
import java.util.ArrayList;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    // Constructor
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Business method
    public List<TaskResponse> getAllTasks() {

        List<Task> tasks = taskRepository.findAll();

        List<TaskResponse> responses = new ArrayList<>();

        tasks.forEach(task -> {

            TaskResponse response = new TaskResponse();

            response.setId(task.getId());
            response.setTitle(task.getTitle());
            response.setDescription(task.getDescription());
            response.setCompleted(task.isCompleted());

            responses.add(response);
        });

        return responses;
    }

    // Additional business method to create a new task
    public TaskResponse createTask(TaskRequest request) {

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());

        Task savedTask = taskRepository.save(task);

        TaskResponse response = new TaskResponse();

        response.setId(savedTask.getId());
        response.setTitle(savedTask.getTitle());
        response.setDescription(savedTask.getDescription());
        response.setCompleted(savedTask.isCompleted());

        return response;
    }

    public TaskResponse getTaskById(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Task not found with ID: " + id));

        TaskResponse response = new TaskResponse();

        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setCompleted(task.isCompleted());

        return response;
    }

    // Additional business method to update an existing task

    public TaskResponse updateTask(Long id, TaskRequest request) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Task not found with ID: " + id));

        existingTask.setTitle(request.getTitle());
        existingTask.setDescription(request.getDescription());
        existingTask.setCompleted(request.isCompleted());

        Task updatedTask = taskRepository.save(existingTask);

        TaskResponse response = new TaskResponse();

        response.setId(updatedTask.getId());
        response.setTitle(updatedTask.getTitle());
        response.setDescription(updatedTask.getDescription());
        response.setCompleted(updatedTask.isCompleted());

        return response;
    }

    // Additional business method to delete a task by ID
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
