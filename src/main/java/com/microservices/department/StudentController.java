package com.microservices.department;

import org.springframework.web.bind.annotation.*;


@RestController
public class StudentController {
    @GetMapping("/")
    public String getAllStudents() {
        return "hello world!";
    }
    @GetMapping("/{id}")
    public String getStudent(@PathVariable int id) {
        return "ragul";
    }
    @GetMapping("/ragul/{name}}")
    public String getStudent(@PathVariable String name) {
        return "hellow "+name;
    }
}
