package com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.service;

import com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.model.Student;
import com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepo repo;

    public StudentRepo getRepo() {
        return repo;
    }

    @Autowired
    public void setRepo(StudentRepo repo) {
        this.repo = repo;
    }

    public boolean addStudent(Student student){
        return  repo.addStudent(student);
    }

    public boolean updateStudent(int rollno,int upMarks){
       Student s= repo.getStudent(rollno);
        System.out.println(s);
       if(s ==null){
           return false;
       }
       return repo.updateStudent(s,upMarks);

    }
    public boolean deleteStudent(int rollno){
        Student s= repo.getStudent(rollno);
        System.out.println(s);
        if(s ==null){
            return false;
        }
        return repo.deleteStudent(s);

    }

    public List<Student> getAllStudents(){
        return repo.getAllStudents();
    }
}
