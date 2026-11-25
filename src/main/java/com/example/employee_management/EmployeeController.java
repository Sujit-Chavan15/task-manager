
package com.example.employee_management;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping("/api/employees")
    public String getEmployees() {
        return "Your Employee API is working Fine!";
    }
}
