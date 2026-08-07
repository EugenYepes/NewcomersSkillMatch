<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Counselor Postings</title>
</head>
<body>
    <h2>Welcome to the Counselor Panel, <c:out value="${sessionScope.user.name}"/>!</h2>
    <p>Manage your postings here.</p>

    <ul>
        <li><a href="${pageContext.request.contextPath}/recommendations">Personalized Recommendations Tool</a></li>
        <li><a href="${pageContext.request.contextPath}/manage_jobs">Create Job Posting</a></li>
        <li><a href="${pageContext.request.contextPath}/clients">Client Progress Dashboard</a></li>
        <li><a href="${pageContext.request.contextPath}/analytics">Analytics Dashboard</a></li>
    </ul>

    <c:if test="${not empty requestScope.jobs}">
        <h3>Current Job Postings (<c:out value="${requestScope.jobs.size()}"/>)</h3>
        <table border="1" cellpadding="5">
            <tr>
                <th>Title</th>
                <th>Employer</th>
                <th>Location</th>
                <th>Type</th>
                <th>Deadline</th>
            </tr>
            <c:forEach var="job" items="${requestScope.jobs}">
                <tr>
                    <td><c:out value="${job.title}"/></td>
                    <td><c:out value="${job.employer}"/></td>
                    <td><c:out value="${job.location}"/></td>
                    <td><c:out value="${job.jobType}"/></td>
                    <td><c:out value="${job.deadline}"/></td>
                </tr>
            </c:forEach>
        </table>
    </c:if>

    <br>
    <form action="${pageContext.request.contextPath}/logout" method="post">
        <button type="submit">Logout</button>
    </form>
</body>
</html>
