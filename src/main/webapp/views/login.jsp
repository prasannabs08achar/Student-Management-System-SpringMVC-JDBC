<%@page language="Java" %>

<html>
    <head>
        <title>Login Page</title>
    </head>

    <body>
        <form action="login" method="post">
        <label>Enter your email:</label>
        <input type="text" name="email" id="email"/>
        <label>Enter your password:</label>
         <input type="password" name="pass" id="pass"/>
          <button type="submit">Login</button>
          </form>
    </body>
</html>