package com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.service;

import com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.repository.LoginRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    private LoginRepo repo;

    public LoginRepo getRepo() {
        return repo;
    }

    @Autowired
    public void setRepo(LoginRepo repo) {
        this.repo = repo;
    }

    public boolean addDetails(String email,String password){
        boolean val=repo.validateUser(email,password);

        if(val){
            return false;
        }
        return repo.addUser(email,password);
    }
    public boolean checkLogin(String email, String password){
        return repo.validateUser(email,password);
    }
}
