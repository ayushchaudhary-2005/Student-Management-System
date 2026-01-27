package com.example.studentmanagementsystem.controllers;

import com.example.studentmanagementsystem.model.StudentModel;
import com.example.studentmanagementsystem.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }
    @PostMapping("/add")
    public StudentModel addStudent(@RequestBody StudentModel student){
        return service.addStudent(student);
    }
    @GetMapping("/students")
    public List<StudentModel> getStudents() {
        return service.getStudents();
    }

    @PutMapping("/update/{id}")
    public StudentModel updateStudent(@PathVariable String id,@RequestBody StudentModel student){
        return service.updateStudent(id, student);
    }

    //delete
    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable String id){
        service.deleteStudent(id);
    }
}
