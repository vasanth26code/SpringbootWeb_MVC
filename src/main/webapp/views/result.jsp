<%@page language = "java" %>

<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    <body>
        <%-- for both common --%>
        <%-- <h2> Result is ${result} this is jstl way of displaying result </h2> --%>

        <%-- for springboot way --%>
        <%-- <h2>Hello World Result === <%= session.getAttribute("result") %> </h2> --%>

        <%-- for springframework way of mvc --%>
        <h2>
        Hello world Resultt =
        <%=
        request.getAttribute("result")
        %>
        </h2>


    </body>
</html>