package com.example.taskmanager.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.taskmanager.repository.TaskRepository;
import java.util.List;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.dto.TaskResponse;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Optional;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void getAllTasks_shouldReturnTaskResponses() {

        // 1. Create a sample task
        Task task = new Task();
        task.setId(1L);
        task.setTitle("Learn Java");
        task.setDescription("Practice Java basics");
        task.setCompleted(false);

        // 2. Configure fake repository behavior
        when(taskRepository.findAll()).thenReturn(List.of(task));

        // 3. Call the actual service method
        List<TaskResponse> responses = taskService.getAllTasks();

        // 4. Verify the result
        assertEquals(1, responses.size());
        assertEquals(1L, responses.get(0).getId());
        assertEquals("Learn Java", responses.get(0).getTitle());
        assertEquals("Practice Java basics", responses.get(0).getDescription());
        assertEquals(false, responses.get(0).isCompleted());
    }

    @Test
    void createTask_shouldReturnSavedTaskResponse() {

        // 1. Create request data
        TaskRequest request = new TaskRequest();
        request.setTitle("Learn Spring Boot");
        request.setDescription("Practice unit testing");
        request.setCompleted(false);

        // 2. Prepare the saved task
        Task savedTask = new Task();
        savedTask.setId(2L);
        savedTask.setTitle("Learn Spring Boot");
        savedTask.setDescription("Practice unit testing");
        savedTask.setCompleted(false);

        // 3. Configure fake repository behavior
        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        // 4. Call the actual service method
        TaskResponse response = taskService.createTask(request);

        // 5. Verify the response
        assertEquals(2L, response.getId());
        assertEquals("Learn Spring Boot", response.getTitle());
        assertEquals("Practice unit testing", response.getDescription());
        assertEquals(false, response.isCompleted());
    }

    @Test
    void getTaskById_shouldReturnTaskResponse() {

        // 1. Prepare a task
        Task task = new Task();
        task.setId(1L);
        task.setTitle("Learn Java");
        task.setDescription("Practice Java basics");
        task.setCompleted(false);

        // 2. Configure mock repository behavior
        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        // 3. Call the service method
        TaskResponse response = taskService.getTaskById(1L);

        // 4. Verify the response
        assertEquals(1L, response.getId());
        assertEquals("Learn Java", response.getTitle());
        assertEquals("Practice Java basics", response.getDescription());
        assertEquals(false, response.isCompleted());
    }

    @Test
    void updateTask_shouldReturnUpdatedTaskResponse() {

        // 1. Prepare an existing task
        Task existingTask = new Task();
        existingTask.setId(1L);
        existingTask.setTitle("Learn Java");
        existingTask.setDescription("Old description");
        existingTask.setCompleted(false);

        // 2. Prepare updated request data
        TaskRequest request = new TaskRequest();
        request.setTitle("Learn Spring Boot");
        request.setDescription("Updated description");
        request.setCompleted(true);

        // 3. Configure mock repository behavior
        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(existingTask));

        when(taskRepository.save(any(Task.class)))
                .thenReturn(existingTask);

        // 4. Call the service method
        TaskResponse response = taskService.updateTask(1L, request);

        // 5. Verify the updated response
        assertEquals(1L, response.getId());
        assertEquals("Learn Spring Boot", response.getTitle());
        assertEquals("Updated description", response.getDescription());
        assertEquals(true, response.isCompleted());
    }

    @Test
    void deleteTask_shouldCallRepositoryDeleteById() {

        // 1. Call the service method
        taskService.deleteTask(1L);

        // 2. Verify repository method was called
        verify(taskRepository).deleteById(1L);
    }

}