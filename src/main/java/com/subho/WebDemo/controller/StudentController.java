package com.subho.WebDemo.controller;

import com.subho.WebDemo.Dto.Student;
import com.subho.WebDemo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService service;

    @GetMapping("/getAll")
    public List<Student> getAllStudent(){
        System.out.println("Controller Running..");
        List<Student> allStudents = service.getAllStudents();
        return allStudents;

    }
    @PostMapping("/save")
    public Student insertData(@RequestBody Student student){
        System.out.println(student);
        service.saveStudent(student);
        return student;
    }

    @DeleteMapping("/{id}")
    public void deleteStudentById(@PathVariable int id){
        System.out.println("Student id = "+id);
        service.deleteStudentById(id);

    }
}
