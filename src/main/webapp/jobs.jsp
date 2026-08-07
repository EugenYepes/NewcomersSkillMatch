<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Available Jobs</title>
</head>
<body>
    <h2>Available Jobs</h2>

    <c:if test="${param.applied eq 'true'}">
        <p style="color:green;">Application submitted successfully!</p>
    </c:if>
    <c:if test="${param.error eq 'already_applied'}">
        <p style="color:red;">You have already applied for this job.</p>
    </c:if>

    <c:choose>
        <c:when test="${empty requestScope.jobs}">
            <p>No jobs available at the moment.</p>
        </c:when>
        <c:otherwise>
            <table border="1" cellpadding="5">
                <tr>
                    <th>Title</th>
                    <th>Description</th>
                    <th>Location</th>
                    <th>Job Type</th>
                    <th>Action</th>
                </tr>
                <c:forEach var="job" items="${requestScope.jobs}">
                    <tr>
                        <td><c:out value="${job.title}"/></td>
                        <td><c:out value="${job.description}"/></td>
                        <td><c:out value="${job.location}"/></td>
                        <td><c:out value="${job.jobType}"/></td>
                        <td>
                            <form action="${pageContext.request.contextPath}/applications" method="post" style="margin:0;">
                                <input type="hidden" name="action" value="apply">
                                <input type="hidden" name="jobId" value="${job.id}">
                                <c:choose>
                                    <c:when test="${appliedJobIds.contains(job.id)}">
                                        <button type="button" disabled>Already Applied</button>
                                    </c:when>
                                    <c:otherwise>
                                        <button type="submit">Apply</button>
                                    </c:otherwise>
                                </c:choose>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>

    <br>
    <a href="${pageContext.request.contextPath}/dashboard">Back to Dashboard</a>
</body>
</html>
