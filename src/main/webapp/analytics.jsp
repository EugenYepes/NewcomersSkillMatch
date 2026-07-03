<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.skillmatch.domain.ClientProgressDTO" %>
<%
    List<ClientProgressDTO> clientProgress = (List<ClientProgressDTO>) request.getAttribute("clientProgress");
    Map<String, Integer> mostViewedJobs = (Map<String, Integer>) request.getAttribute("mostViewedJobs");
    List<String> counselorActivities = (List<String>) request.getAttribute("counselorActivities");
%>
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
    <p><a href="${pageContext.request.contextPath}/clients">Back to Clients List</a> | <a href="${pageContext.request.contextPath}/manage-jobs">Manage Jobs</a></p>
    
    <div class="section">
        <h3>Applications per User</h3>
        <table>
            <tr>
                <th>User Name</th>
                <th>Email</th>
                <th>Total Applications</th>
            </tr>
            <% if (clientProgress != null) { 
                for (ClientProgressDTO cp : clientProgress) { %>
            <tr>
                <td><%= cp.getClient().getName() %></td>
                <td><%= cp.getClient().getEmail() %></td>
                <td><%= cp.getTotalApplications() %></td>
            </tr>
            <%  }
               } %>
        </table>
    </div>

    <div class="section">
        <h3>Most Viewed Job Categories</h3>
        <table>
            <tr>
                <th>Job Type (Category)</th>
                <th>Total Views</th>
            </tr>
            <% if (mostViewedJobs != null) { 
                for (Map.Entry<String, Integer> entry : mostViewedJobs.entrySet()) { %>
            <tr>
                <td><%= entry.getKey() %></td>
                <td><%= entry.getValue() %></td>
            </tr>
            <%  }
               } %>
        </table>
    </div>

    <div class="section">
        <h3>Counselor Activity Log</h3>
        <div style="height: 300px; overflow-y: scroll; border: 1px solid #ccc; padding: 10px; width: 60%;">
            <% if (counselorActivities != null && !counselorActivities.isEmpty()) { 
                for (String activity : counselorActivities) { %>
                <p><%= activity %></p>
            <%  }
               } else { %>
                <p>No activity recorded yet.</p>
            <% } %>
        </div>
    </div>
</body>
</html>
