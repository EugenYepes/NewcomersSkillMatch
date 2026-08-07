<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Register</title>
</head>
<body>
    <h2>Register</h2>
    <c:if test="${not empty requestScope.error}">
        <p style="color:red;"><c:out value="${requestScope.error}"/></p>
    </c:if>
    <form action="${pageContext.request.contextPath}/register" method="post">
        <label>Email:</label>
        <input type="email" name="email" required><br><br>

        <label>Name:</label>
        <input type="text" name="name" required><br><br>

        <label>Password:</label>
        <input type="password" name="password" required><br><br>

        <label>Role:</label>
        <select name="role">
            <option value="NEWCOMER">Newcomer</option>
            <option value="COUNSELOR">Counselor</option>
        </select><br><br>

        <button type="submit">Register</button>
    </form>
    <p>Already have an account? <a href="${pageContext.request.contextPath}/login">Login here</a></p>
</body>
</html>
