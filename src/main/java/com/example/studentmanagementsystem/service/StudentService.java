package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.model.StudentModel;
import com.example.studentmanagementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentModel addStudent(StudentModel student){
        return repository.save(student);
    }

    public List<StudentModel> getStudents() {
        return repository.findAll();
    }

    public StudentModel updateStudent(String id,StudentModel student){
        StudentModel existingStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Student found"));

        existingStudent.setName(student.getName());
        existingStudent.setAge(student.getAge());
        existingStudent.setEmail(student.getEmail());

        return repository.save(existingStudent);
    }

    //delete
    public void deleteStudent(String id){
        repository.deleteById(id);
    }
}
