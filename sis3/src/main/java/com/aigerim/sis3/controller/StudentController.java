package com.aigerim.sis3.controller;

import org.springframework.web.bind.annotation.*;
import com.aigerim.sis3.entity.StudentInf;
import com.aigerim.sis3.service.StudentService;
import java.util.List;


@RestController
@RequestMapping("/api")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) {
        this.service = service;
    }
    @GetMapping("/students")
    public List<StudentInf> getAll() {
        return service.getAllStudents();
    }
    @GetMapping("/top")
    public List<StudentInf> getTopStudents(@RequestParam double overallGrade) {
        return service.getTopStudents(overallGrade);
    }
    @PostMapping("/students")
    public StudentInf createStudent(@RequestBody StudentInf st) {
        return service.createStudents(st);
    }
}
