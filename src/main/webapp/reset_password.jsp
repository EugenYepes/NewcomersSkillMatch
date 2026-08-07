<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Reset Password</title>
</head>
<body>
    <h2>Reset Password</h2>

    <c:if test="${not empty requestScope.errorMessage}">
        <p style="color:red;"><c:out value="${requestScope.errorMessage}"/></p>
    </c:if>

    <c:choose>
        <c:when test="${not empty requestScope.successMessage}">
            <p style="color:green;"><c:out value="${requestScope.successMessage}"/></p>
            <p><a href="${pageContext.request.contextPath}/login">Go to Login</a></p>
        </c:when>
        <c:otherwise>
            <form action="${pageContext.request.contextPath}/reset_password" method="post">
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
        </c:otherwise>
    </c:choose>
</body>
</html>
