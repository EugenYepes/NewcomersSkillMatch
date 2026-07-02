<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.skillmatch.domain.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !user.getRole().name().equals("NEWCOMER")) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>
<html>
<head>
    <title>Newcomer Dashboard</title>
</head>
<body>
    <h2>Welcome to the Newcomer Dashboard, <%= user.getName() %>!</h2>
    <p>Your email is: <%= user.getEmail() %></p>
    
    <ul>
        <li><a href="${pageContext.request.contextPath}/profile">My Profile</a></li>
    </ul>
    
    <!-- Dashboard content goes here -->
    
    <br>
    <form action="${pageContext.request.contextPath}/logout" method="post">
        <button type="submit">Logout</button>
    </form>
</body>
</html>
