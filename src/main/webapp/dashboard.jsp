<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.skillmatch.domain.User" %>
<%@ page import="com.skillmatch.domain.Application" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !user.getRole().name().equals("NEWCOMER")) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
    List<Application> applications = (List<Application>) request.getAttribute("applications");
%>
<html>
<head>
    <title>Newcomer Dashboard</title>
    <style>
        .deadline { color: red; font-weight: bold; }
    </style>
</head>
<body>
    <h2>Welcome to the Newcomer Dashboard, <%= user.getName() %>!</h2>
    <p>Your email is: <%= user.getEmail() %></p>
    <% if (!user.isEmailValidated()) { %>
        <div style="background-color: #ffcccc; padding: 10px; margin-bottom: 10px; border: 1px solid red;">
            Your email is not validated. 
            <form action="${pageContext.request.contextPath}/verify-email" method="post" style="display:inline;">
                <button type="submit">Verify Email</button>
            </form>
        </div>
    <% } else { %>
        <p style="color: green;">Email Validated &check;</p>
    <% } %>
    
    <ul>
        <li><a href="${pageContext.request.contextPath}/profile">My Profile</a></li>
        <li><a href="${pageContext.request.contextPath}/jobs">View Available Jobs</a></li>
    </ul>
    
    <hr>
    
    <h3>My Applications</h3>
    <% if ("true".equals(request.getParameter("reminderSaved"))) { %>
        <p style="color:green;">Reminder updated successfully!</p>
    <% } %>

    <% if (applications == null || applications.isEmpty()) { %>
        <p>You haven't applied to any jobs yet.</p>
    <% } else { %>
        <table border="1" cellpadding="5">
            <tr>
                <th>Job Title</th>
                <th>Status</th>
                <th>Applied At</th>
                <th>Reminder / Deadline</th>
                <th>Action</th>
            </tr>
            <% for (Application app : applications) { 
                boolean isUpcoming = app.isUpcomingReminder();
            %>
                <tr>
                    <td><%= app.getJobPosting() != null ? app.getJobPosting().getTitle() : "Unknown Job" %></td>
                    <td><%= app.getStatus() %></td>
                    <td><%= app.getAppliedAt() %></td>
                    <td class="<%= isUpcoming ? "deadline" : "" %>">
                        <%= app.getReminderDate() != null ? app.getReminderDate() : "Not set" %>
                        <% if (isUpcoming) { %> (Upcoming!) <% } %>
                    </td>
                    <td>
                        <form action="${pageContext.request.contextPath}/applications" method="post" style="margin:0;">
                            <input type="hidden" name="action" value="reminder">
                            <input type="hidden" name="applicationId" value="<%= app.getId() %>">
                            <input type="date" name="reminderDate" value="<%= app.getReminderDate() != null ? app.getReminderDate().toString() : "" %>">
                            <button type="submit">Set</button>
                        </form>
                    </td>
                </tr>
            <% } %>
        </table>
    <% } %>
    
    <br>
    <form action="${pageContext.request.contextPath}/logout" method="post">
        <button type="submit">Logout</button>
    </form>
</body>
</html>
