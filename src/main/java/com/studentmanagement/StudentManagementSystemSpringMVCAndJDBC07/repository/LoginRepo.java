package com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.repository;

import com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.model.Login;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LoginRepo {
    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public boolean addUser(String email, String password){
        String query="insert into login values(?,?)";
        try {
            int row=jdbc.update(query,email,password);
            System.out.println(row);
            return row > 0;
        } catch (Exception e) {
            return  false;
        }

    }



    public boolean validateUser(String email, String password){
        String sql = "SELECT * FROM Login WHERE email=? AND password=?";
        try {
            RowMapper<Login> mapper = (rs, rowNum) -> {
                Login login = new Login();
                login.setEmail(rs.getString("email"));
                login.setPassword(rs.getString("password"));
                return login;
            };

            List<Login> list = jdbc.query(sql, mapper, email, password);
//        System.out.println(list);
            return !list.isEmpty();
        } catch (Exception e) {
            return false;
        }

    }
}
