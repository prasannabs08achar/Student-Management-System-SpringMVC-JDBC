<%@page language="java" %>

<html>

    <head>
        <title>Add Student</title>
    </head>
    <body>
    <p> ${error}</p>
        <form action="add-student" method="post">
            <label>Enter Student Roll No:</label>
            <input type="number" name="rollno" />
            <label>Enter Student Name:</label>
             <input type="text" name="name" />
             <label>Enter Student Marks</label>
              <input type="number" name="marks" />
             <label>Enter Student Age:</label>
              <input type="number" name="age" />
             <button type="submit">Add Student</button>
        </form>
    </body>
</html>
