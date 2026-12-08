package com.saatvik.studentapp.controller;

import com.saatvik.studentapp.dto.Student;
import com.saatvik.studentapp.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("student")
public class StudentController {

    @Value("${test-key}")
    private String testKey;

    @Value("${student.max-results:50}")
    private int maxResults;

    private StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
        System.out.println(testKey);
    }

    @GetMapping
    public List<Student> getAll(){
        return studentService.getAll().stream()
                .filter(s -> s.getId() > 1)
                .limit(maxResults)
                .toList();
    }



    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id){
        return studentService.getById(id);
    }

    @PostMapping
    public Student saveStudent(@Valid @RequestBody Student student){
        return studentService.saveStudent(student);
    }

}
