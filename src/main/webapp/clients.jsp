<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Client Progress Monitoring</title>
</head>
<body>
    <h2>Client Progress Monitoring</h2>

    <c:choose>
        <c:when test="${empty requestScope.clients}">
            <p>No registered clients found.</p>
        </c:when>
        <c:otherwise>
            <table border="1" cellpadding="5">
                <tr>
                    <th>Client ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Total Applications Submitted</th>
                </tr>
                <c:forEach var="client" items="${requestScope.clients}">
                    <tr>
                        <td><c:out value="${client.client.id}"/></td>
                        <td><c:out value="${client.client.name}"/></td>
                        <td><c:out value="${client.client.email}"/></td>
                        <td><strong><c:out value="${client.totalApplications}"/></strong></td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>

    <br>
    <a href="${pageContext.request.contextPath}/analytics">Analytics Dashboard</a> |
    <a href="${pageContext.request.contextPath}/postings">Back to Counselor Panel</a>
</body>
</html>
