<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Personalized Recommendations</title>
</head>
<body>
    <h2>Personalized Recommendations</h2>

    <form action="${pageContext.request.contextPath}/recommendations" method="get">
        <fieldset>
            <legend>Select Target Profile</legend>
            <label>Newcomer:</label>
            <select name="targetUserId" required>
                <option value="">-- Select Newcomer --</option>
                <c:forEach var="newcomer" items="${requestScope.newcomers}">
                    <option value="${newcomer.id}"
                        <c:if test="${param.targetUserId eq newcomer.id}">selected</c:if>>
                        <c:out value="${newcomer.name}"/> (<c:out value="${newcomer.email}"/>)
                    </option>
                </c:forEach>
            </select>
        </fieldset>

        <fieldset>
            <legend>Strategy &amp; Filters</legend>

            <label>Strategy:</label>
            <select name="strategy">
                <option value="SKILL"     <c:if test="${param.strategy eq 'SKILL'}">selected</c:if>>Skill-Based</option>
                <option value="LOCATION"  <c:if test="${param.strategy eq 'LOCATION'}">selected</c:if>>Location-Based</option>
            </select><br><br>

            <label>Filter Location:</label>
            <input type="text" name="location" value="<c:out value='${param.location}'/>"><br><br>

            <label>Filter Job Type:</label>
            <input type="text" name="jobType" value="<c:out value='${param.jobType}'/>"><br><br>

            <label>Filter Language:</label>
            <input type="text" name="language" value="<c:out value='${param.language}'/>"><br><br>
        </fieldset>

        <button type="submit">Generate Recommendations</button>
    </form>

    <hr>

    <h3>Results</h3>
    <c:choose>
        <c:when test="${not empty requestScope.recommendations}">
            <table border="1" cellpadding="5">
                <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th>Description</th>
                    <th>Location</th>
                    <th>Job Type</th>
                    <th>Skills</th>
                    <th>Languages</th>
                </tr>
                <c:forEach var="job" items="${requestScope.recommendations}">
                    <tr>
                        <td><c:out value="${job.id}"/></td>
                        <td><c:out value="${job.title}"/></td>
                        <td><c:out value="${job.description}"/></td>
                        <td><c:out value="${job.location}"/></td>
                        <td><c:out value="${job.jobType}"/></td>
                        <td><c:out value="${job.requiredSkillsFormatted}"/></td>
                        <td><c:out value="${job.requiredLanguagesFormatted}"/></td>
                    </tr>
                </c:forEach>
            </table>
        </c:when>
        <c:when test="${requestScope.recommendations != null}">
            <p>No matching jobs found.</p>
        </c:when>
        <c:otherwise>
            <p>Please select a Newcomer and execute the engine.</p>
        </c:otherwise>
    </c:choose>

    <br>
    <a href="${pageContext.request.contextPath}/postings">Back to Panel</a>
</body>
</html>
