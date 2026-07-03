<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <h2>Login</h2>
    <% if (request.getParameter("registered") != null) { %>
        <p style="color:green;">Registration successful! Please login.</p>
    <% } %>
    <% if (request.getAttribute("error") != null) { %>
        <p style="color:red;"><%= request.getAttribute("error") %></p>
    <% } %>
    <form action="${pageContext.request.contextPath}/login" method="post">
        <label>Email:</label>
        <input type="email" name="email" required><br><br>
        
        <label>Password:</label>
        <input type="password" name="password" required><br><br>
        
        <button type="submit">Login</button>
    </form>
    
    <p><a href="${pageContext.request.contextPath}/reset-password">Forgot Password?</a></p>
    <p>Don't have an account? <a href="${pageContext.request.contextPath}/register">Register here</a></p>
</body>
</html>
