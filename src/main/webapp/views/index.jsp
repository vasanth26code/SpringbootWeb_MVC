<%@page language = "java" %>

<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    <body>
        <h2>Hello World Calculator</h2>

        <form action="add">
            <lable for="num1">Enter your first number : </lable>
            <input type="text" id="num1" name="num1"></input><br>

            <lable for="num2">Enter your second number : </lable>
            <input type="text" id="num2" name="num2"></input><br>

            <input type="submit" value="submit">
        </form>
    </body>
</html>