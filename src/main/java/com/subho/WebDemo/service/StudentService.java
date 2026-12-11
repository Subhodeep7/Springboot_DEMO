package com.subho.WebDemo.service;

import com.subho.WebDemo.Dto.Student;
import com.subho.WebDemo.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {


    @Autowired
    StudentRepo studentRepo;

    public List<Student> getAllStudents(){
        System.out.println("Service Running");
        List<Student> allStudent = studentRepo.getAllStudent();
        return allStudent;
    }

    public void saveStudent(Student student){
        studentRepo.saveStudent(student);
    }

    public void deleteStudentById(int id) {
        studentRepo.deleteStudentById(id);
    }
}
