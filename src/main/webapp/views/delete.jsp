<%@page language="java" %>

<html>

    <head>
        <title>Delete Student</title>
    </head>
    <body>
        <p> ${error}</p>
        <form action="delete-student" method="post">
            <label>Enter Student Roll No to delete:</label>
            <input type="number" name="rollno" />
             <button type="submit">Delete Student</button>
         </form>
    </body>

</html>