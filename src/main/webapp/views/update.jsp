<%@page language="java" %>

<html>

    <head>
        <title>Update Student</title>
    </head>
    <body>
    <p> ${error}</p>
    <form action="update-student" method="post">
        <label>Enter Student Roll No to update:</label>
        <input type="number" name="rollno" />
        <label>Enter the Marks to update:</label>
        <input type="number" name="upMarks" />
         <button type="submit">Update Student</button>
     </form>
    </body>

</html>