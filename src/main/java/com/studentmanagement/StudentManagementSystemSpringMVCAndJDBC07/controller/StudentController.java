package com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.controller;

import com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.model.Student;
import com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

@Controller
public class StudentController {

    private StudentService studentService;

    public StudentService getStudentService() {
        return studentService;
    }

    @Autowired
    public void setStudentService(StudentService studentService) {
        this.studentService = studentService;
    }

    //    I think I have to put this in home controller.
    @RequestMapping("/")
    public String home(){
        return "home";
    }
    @RequestMapping("/user")
    public  String user(){
        return "user";
    }
    @RequestMapping(value = "/add-student", method = RequestMethod.GET)
    public String showAddStudent(){
        return "add-student";

    }
    @RequestMapping(value = "/add-student", method = RequestMethod.POST)
    public String processAddStudent(int rollno, String name, int marks, int age, Model model){
        Student student=new Student();
        student.setRollno(rollno);
        student.setName(name);
        student.setMarks(marks);
        student.setAge(age);
        boolean val=studentService.addStudent(student);
        if(val){
            model.addAttribute("Student",student);

            return "successful";
        }
        model.addAttribute("error","Student with entered roll no already present");
        return "add-student";


    }
    @RequestMapping(value = "/update-student", method = RequestMethod.GET)
    public String showUpdateStudent(){
        return "update";
    }

    @RequestMapping(value = "/update-student", method = RequestMethod.POST)
    public String processUpdateStudent(int rollno,int upMarks, Model model){
        if(rollno==0){
            model.addAttribute("error","Student roll no cannot be 0 ");
        }
        boolean val= studentService.updateStudent(rollno,upMarks);
        if(val){
            return "redirect:/user";
        }

        model.addAttribute("error","Error occured while updating the student details");
        return "update";

    }

    @RequestMapping(value = "/delete-student", method = RequestMethod.GET)
    public String shoDeleteStudent(){
        return "delete";
    }

    @RequestMapping(value = "/delete-student", method = RequestMethod.POST)
    public String processDeleteStudent(int rollno, Model model){
        if(rollno==0){
            model.addAttribute("error","Student roll no cannot be 0 ");
        }
        boolean val= studentService.deleteStudent(rollno);
        if(val){
            return "redirect:/user";
        }

        model.addAttribute("error","Error occured while updating the student details");
        return "update";

    }

    @RequestMapping("/view-student")
    public String viewStudents(Model model){

        List<Student> students = studentService.getAllStudents();

        model.addAttribute("students", students);

        return "show";
    }

}
