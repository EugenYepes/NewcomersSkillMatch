<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Newcomer Dashboard</title>
    <style>
        .deadline { color: red; font-weight: bold; }
    </style>
</head>
<body>
    <h2>Welcome to the Newcomer Dashboard, <c:out value="${sessionScope.user.name}"/>!</h2>
    <p>Your email is: <c:out value="${sessionScope.user.email}"/></p>

    <c:choose>
        <c:when test="${not sessionScope.user.emailValidated}">
            <div style="background-color: #ffcccc; padding: 10px; margin-bottom: 10px; border: 1px solid red;">
                Your email is not validated.
                <form action="${pageContext.request.contextPath}/verify_email" method="post" style="display:inline;">
                    <button type="submit">Verify Email</button>
                </form>
            </div>
        </c:when>
        <c:otherwise>
            <p style="color: green;">Email Validated &#x2713;</p>
        </c:otherwise>
    </c:choose>

    <ul>
        <li><a href="${pageContext.request.contextPath}/profile">My Profile</a></li>
        <li><a href="${pageContext.request.contextPath}/jobs">View Available Jobs</a></li>
    </ul>

    <hr>

    <h3>My Applications</h3>
    <c:if test="${param.reminderSaved eq 'true'}">
        <p style="color:green;">Reminder updated successfully!</p>
    </c:if>

    <c:choose>
        <c:when test="${empty requestScope.applications}">
            <p>You haven't applied to any jobs yet.</p>
        </c:when>
        <c:otherwise>
            <table border="1" cellpadding="5">
                <tr>
                    <th>Job Title</th>
                    <th>Status</th>
                    <th>Applied At</th>
                    <th>Reminder / Deadline</th>
                    <th>Action</th>
                </tr>
                <c:forEach var="app" items="${requestScope.applications}">
                    <tr>
                        <td>
                            <c:choose>
                                <c:when test="${not empty app.jobPosting}">
                                    <c:out value="${app.jobPosting.title}"/>
                                </c:when>
                                <c:otherwise>Unknown Job</c:otherwise>
                            </c:choose>
                        </td>
                        <td><c:out value="${app.status}"/></td>
                        <td><c:out value="${app.appliedAt}"/></td>
                        <td class="${app.upcomingReminder ? 'deadline' : ''}">
                            <c:choose>
                                <c:when test="${not empty app.reminderDate}">
                                    <c:out value="${app.reminderDate}"/>
                                    <c:if test="${app.upcomingReminder}"> (Upcoming!)</c:if>
                                </c:when>
                                <c:otherwise>Not set</c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <form action="${pageContext.request.contextPath}/applications" method="post" style="margin:0;">
                                <input type="hidden" name="action" value="reminder">
                                <input type="hidden" name="applicationId" value="${app.id}">
                                <input type="date" name="reminderDate" value="${app.reminderDate}">
                                <button type="submit">Set</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>

    <br>
    <form action="${pageContext.request.contextPath}/logout" method="post">
        <button type="submit">Logout</button>
    </form>
</body>
</html>
