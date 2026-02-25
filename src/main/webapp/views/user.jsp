<%@page language="Java" %>

<html>
    <head>
        <title>User</title>
    </head>

    <body>
        <h1> Login Successful </h>
        <p>Your email id is ${email}</p>
        <form action="add-student">
             <button type="submit">Add Student</button>
         </form>

         <form action="update-student">
             <button type="submit">Update Student</button>
         </form>

         <form action="delete-student">
             <button type="submit">Delete Student</button>
          </form>

          <form action="view-student">
             <button type="submit">View Student</button>
           </form>


    </body>

</html>