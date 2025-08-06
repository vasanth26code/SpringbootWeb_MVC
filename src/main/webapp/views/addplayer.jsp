<%@page language ="java" %>
<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    <body>
        <h2>
        Add Player details
        </h2>
            <form action="addplayer">

                <lable for="pid">Enter player ID : </lable>
                <input type="text" id="pid" name="pid"></input><br>

                <%-- different input tag for old commented addplayer method <input type="text" id="pid" name="pids"></input><br> --%>

                <lable for="pname">Enter player name : </lable>
                <input type="text" id="pname" name="pname"></input><br>

                <%-- different input tag for old commented addplayer method  <input type="text" id="pname" name="pnames"></input><br> --%>

                <input type="submit" value="submit">

            </form>
    </body>
</html>