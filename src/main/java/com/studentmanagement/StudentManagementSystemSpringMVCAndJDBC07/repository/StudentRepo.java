package com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.repository;

import com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.model.Login;
import com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepo {

    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }


    public  boolean addStudent(Student student){
        String query="insert into student values(?,?,?,?)";
        try {
            int row = jdbc.update(query, student.getRollno(), student.getName(), student.getMarks(), student.getAge());
            System.out.println(row);

            return row > 0;
        }catch (Exception e){
            return false;
        }
    }

    public  Student getStudent(int rollno){
        String query="select * from student where rollno=?";
        try {
            RowMapper<Student> mapper = (rs, rowNum) -> {
                Student student = new Student();
                student.setRollno(rs.getInt("rollno"));
                student.setName(rs.getString("name"));
                student.setMarks(rs.getInt("marks"));
                student.setAge(rs.getInt("age"));
                return student;
            };

           return jdbc.queryForObject(query, mapper, rollno);
//        System.out.println(list);

        } catch (Exception e) {
            return null;
        }
    }

    public boolean updateStudent(Student s,int upMarks){
        String query="update student set marks=? where rollno=?";
        try {
            int row = jdbc.update(query, upMarks, s.getRollno());
//            System.out.println(row);
            return row > 0;
        }
        catch (Exception e){
            return false;
        }

    }
    public boolean deleteStudent(Student s){
        String query="delete from student where rollno=?";
        try {
            int row = jdbc.update(query, s.getRollno());
//            System.out.println(row);
            return row > 0;
        }
        catch (Exception e){
            return false;
        }

    }

    public List<Student> getAllStudents(){

        String sql = "SELECT * FROM student";

        RowMapper<Student> mapper = (rs, rowNum) -> {
            Student s = new Student();
            s.setRollno(rs.getInt("rollno"));
            s.setName(rs.getString("name"));
            s.setMarks(rs.getInt("marks"));
            s.setAge(rs.getInt("age"));
            return s;
        };

        return jdbc.query(sql, mapper);
    }
}
