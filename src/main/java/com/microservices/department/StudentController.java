package com.microservices.department;

import org.springframework.web.bind.annotation.*;


@RestController
public class StudentController {
    @GetMapping("/")
    public String getAllStudents() {
        return "hello world!";
    }
    @GetMapping("/ragul/{name}}")
    public String getStudent(@PathVariable String name) {
        return "hellow "+name;
    }
}
