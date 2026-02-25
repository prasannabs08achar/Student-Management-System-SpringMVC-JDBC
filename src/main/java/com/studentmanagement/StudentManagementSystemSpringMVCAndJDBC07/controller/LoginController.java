package com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.controller;

import com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.model.Login;
import com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.service.LoginService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.HashMap;
import java.util.Map;

@Controller
public class LoginController {

    private LoginService loginService;

    public LoginService getLoginService() {
        return loginService;
    }

    @Autowired
    public void setLoginService(LoginService loginService) {
        this.loginService = loginService;
    }
    @RequestMapping(value = "/sign-up", method = RequestMethod.GET)
    public String showSignUpPage(){
        return "signup";
    }

    @RequestMapping(value = "/sign-up", method = RequestMethod.POST)
    public String processSignUpPage(String email, String pass,Model model){

        boolean val=loginService.addDetails(email,pass);
        if(val){
            return "redirect:/login";
        }
        model.addAttribute("error", "User already exists!");
        return "signup";


    }


    @RequestMapping(value="/login", method = RequestMethod.GET)
    public String showLoginPage(){
        return "login";
    }


    @RequestMapping(value="/login", method = RequestMethod.POST)
//    As i used redirect concept a new request is created insted of forwording it to user page so the data will lost so i have to use session concept.
    public String processLogin(String email, String pass, HttpSession session){

        session.setAttribute("email",email);
        boolean val=loginService.checkLogin(email,pass);

       if(val){

           return "redirect:/user";
       }
        return "login";
    }
}
