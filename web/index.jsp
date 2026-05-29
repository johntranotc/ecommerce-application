<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Redirect</title>
    </head>
    <body>
        <%
            response.sendRedirect("login.jsp");
        %>
    </body>
</html>