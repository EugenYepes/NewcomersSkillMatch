<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <h2>Login</h2>
    <c:if test="${param.registered eq 'true'}">
        <p style="color:green;">Registration successful! Please login.</p>
    </c:if>
    <c:if test="${not empty requestScope.error}">
        <p style="color:red;"><c:out value="${requestScope.error}"/></p>
    </c:if>
    <form action="${pageContext.request.contextPath}/login" method="post">
        <label>Email:</label>
        <input type="email" name="email" required><br><br>

        <label>Password:</label>
        <input type="password" name="password" required><br><br>

        <button type="submit">Login</button>
    </form>

    <p><a href="${pageContext.request.contextPath}/reset_password">Forgot Password?</a></p>
    <p>Don't have an account? <a href="${pageContext.request.contextPath}/register">Register here</a></p>
</body>
</html>
