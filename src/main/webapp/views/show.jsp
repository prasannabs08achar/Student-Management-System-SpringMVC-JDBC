<%@ page language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.studentmanagement.StudentManagementSystemSpringMVCAndJDBC07.model.Student" %>

<html>
<head>
    <title>Show Students</title>
</head>
<body>

<h2>All Students</h2>

<table border="1">
    <tr>
        <th>Roll No</th>
        <th>Name</th>
        <th>Marks</th>
        <th>Age</th>
    </tr>

    <%
        List<Student> students = (List<Student>) request.getAttribute("students");

        if(students != null){
            for(Student s : students){
    %>
        <tr>
            <td><%= s.getRollno() %></td>
            <td><%= s.getName() %></td>
            <td><%= s.getMarks() %></td>
            <td><%= s.getAge() %></td>
        </tr>
    <%
            }
        }
    %>

</table>

</body>
</html>