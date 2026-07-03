<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.skillmatch.domain.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !user.getRole().name().equals("COUNSELOR")) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>
<html>
<head>
    <title>Counselor Postings</title>
</head>
<body>
    <h2>Welcome to the Counselor Panel, <%= user.getName() %>!</h2>
    <p>Manage your postings here.</p>
    
    <ul>
        <li><a href="${pageContext.request.contextPath}/recommendations">Personalized Recommendations Tool</a></li>
        <li><a href="${pageContext.request.contextPath}/manage-jobs">Create Job Posting</a></li>
        <li><a href="${pageContext.request.contextPath}/clients">Client Progress Dashboard</a></li>
        <li><a href="${pageContext.request.contextPath}/analytics">Analytics Dashboard</a></li>
    </ul>
    
    <!-- Counselor content goes here -->
    
    <br>
    <form action="${pageContext.request.contextPath}/logout" method="post">
        <button type="submit">Logout</button>
    </form>
</body>
</html>
