<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Reset Password</title>
</head>
<body>
    <h2>Reset Password</h2>
    
    <% if (request.getAttribute("errorMessage") != null) { %>
        <p style="color:red;"><%= request.getAttribute("errorMessage") %></p>
    <% } %>
    
    <% if (request.getAttribute("successMessage") != null) { %>
        <p style="color:green;"><%= request.getAttribute("successMessage") %></p>
        <p><a href="${pageContext.request.contextPath}/login">Go to Login</a></p>
    <% } else { %>
        <form action="${pageContext.request.contextPath}/reset-password" method="post">
            <p>
                <label>Email:</label><br>
                <input type="email" name="email" required>
            </p>
            <p>
                <label>New Password:</label><br>
                <input type="password" name="newPassword" required>
            </p>
            <button type="submit">Reset Password</button>
        </form>
        <p><a href="${pageContext.request.contextPath}/login">Back to Login</a></p>
    <% } %>
</body>
</html>
