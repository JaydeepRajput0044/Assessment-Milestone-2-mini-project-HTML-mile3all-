<%@ page language="java" %>
<html>
<head><title>Home Page</title></head>
<body>
    <h2>Home Page</h2>
    <%
        String user = (String) session.getAttribute("username");
        if (user != null) {
    %>
        <p>Welcome to <%= user %> <a href="changepassword.html">Change Password</a></p>
    <%
        } else {
            response.sendRedirect("error.jsp");
        }
    %>
</body>
</html>
