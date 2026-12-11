package com.subho.WebDemo.repository;

import com.subho.WebDemo.Dto.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepo {
    List<Student> StudentList = new ArrayList<>();

    public List<Student> getAllStudent(){
        System.out.println("Repo Running...");
        Student s1 = new Student(1,"Subho","Jamshedpur","JavaFullStack");
        Student s2 = new Student(2,"Kriti","Jamshedpur","JavaFullStack");
        Student s3 = new Student(3,"Piyush","Jamshedpur","JavaFullStack");
        Student s4 = new Student(4,"Vaishnav","Jamshedpur","JavaFullStack");

        StudentList.add(s1);
        StudentList.add(s2);
        StudentList.add(s3);
        StudentList.add(s4);

        return StudentList;

    }

    public void saveStudent(Student student){
        StudentList.add(student);
        System.out.println("Student saved");
    }


    public void deleteStudentById(int id) {
        for(Student student:StudentList){
            if(student.getId()==id){
                StudentList.remove(student);
                System.out.println("Student Removed");
                break;
            }
        }
    }
}
