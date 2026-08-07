<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Error</title>
</head>
<body>
    <h2>Something went wrong</h2>
    <p>Error code: <strong><c:out value="${requestScope['javax.servlet.error.status_code']}"/></strong></p>
    <p><c:out value="${requestScope['javax.servlet.error.message']}"/></p>
    <p><a href="${pageContext.request.contextPath}/login">Return to Login</a></p>
</body>
</html>
