<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Analytics Dashboard</title>
    <style>
        .section { margin-bottom: 30px; }
        table { border-collapse: collapse; width: 50%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
        th { background-color: #f4f4f4; }
    </style>
</head>
<body>
    <h2>Analytics Dashboard</h2>
    <p>
        <a href="${pageContext.request.contextPath}/clients">Back to Clients List</a> |
        <a href="${pageContext.request.contextPath}/manage_jobs">Manage Jobs</a>
    </p>

    <div class="section">
        <h3>Applications per User</h3>
        <table>
            <tr>
                <th>User Name</th>
                <th>Email</th>
                <th>Total Applications</th>
            </tr>
            <c:forEach var="cp" items="${requestScope.clientProgress}">
                <tr>
                    <td><c:out value="${cp.client.name}"/></td>
                    <td><c:out value="${cp.client.email}"/></td>
                    <td><c:out value="${cp.totalApplications}"/></td>
                </tr>
            </c:forEach>
        </table>
    </div>

    <div class="section">
        <h3>Most Viewed Job Categories</h3>
        <table>
            <tr>
                <th>Job Type (Category)</th>
                <th>Total Views</th>
            </tr>
            <c:forEach var="entry" items="${requestScope.mostViewedJobs}">
                <tr>
                    <td><c:out value="${entry.key}"/></td>
                    <td><c:out value="${entry.value}"/></td>
                </tr>
            </c:forEach>
        </table>
    </div>

    <div class="section">
        <h3>Counselor Activity Log</h3>
        <div style="height: 300px; overflow-y: scroll; border: 1px solid #ccc; padding: 10px; width: 60%;">
            <c:choose>
                <c:when test="${not empty requestScope.counselorActivities}">
                    <c:forEach var="activity" items="${requestScope.counselorActivities}">
                        <p><c:out value="${activity}"/></p>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <p>No activity recorded yet.</p>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>
