<%@page language="Java" %>

<html>
    <head>
        <title>Sign Up</title>
    </head>

    <body>
        <p >${error}</p>
        <form action="sign-up" method="post">
        <label>Enter your email:</label>
        <input type="text" name="email" id="email"/>

        <label>Enter your password:</label>
         <input type="password" name="pass" id="pass"/>
          <button type="submit">Register</button>
          </form>
    </body>
</html>