
package com.example.taskmanager;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

    @GetMapping("/api/tasks")
    public String getTasks() {
        return "Your Task API is working Fine!";
    }
}
