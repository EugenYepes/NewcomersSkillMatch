<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.skillmatch.domain.User" %>
<%@ page import="com.skillmatch.domain.ClientProgressDTO" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || user.getRole().name().equals("NEWCOMER")) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
    List<ClientProgressDTO> clients = (List<ClientProgressDTO>) request.getAttribute("clients");
%>
<html>
<head>
    <title>Client Progress Monitoring</title>
</head>
<body>
    <h2>Client Progress Monitoring</h2>
    
    <% if (clients == null || clients.isEmpty()) { %>
        <p>No registered clients found.</p>
    <% } else { %>
        <table border="1" cellpadding="5">
            <tr>
                <th>Client ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Total Applications Submitted</th>
            </tr>
            <% for (ClientProgressDTO client : clients) { %>
                <tr>
                    <td><%= client.getClient().getId() %></td>
                    <td><%= client.getClient().getName() %></td>
                    <td><%= client.getClient().getEmail() %></td>
                    <td><strong><%= client.getTotalApplications() %></strong></td>
                </tr>
            <% } %>
        </table>
    <% } %>

    <br>
    <a href="${pageContext.request.contextPath}/analytics">Analytics Dashboard</a> |
    <a href="${pageContext.request.contextPath}/postings.jsp">Back to Counselor Panel</a>
</body>
</html>
