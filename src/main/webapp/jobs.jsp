<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.skillmatch.domain.User" %>
<%@ page import="com.skillmatch.domain.JobPosting" %>
<%@ page import="com.skillmatch.service.ApplicationService" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    List<JobPosting> jobs = (List<JobPosting>) request.getAttribute("jobs");
    ApplicationService appService = (ApplicationService) request.getAttribute("applicationService");
%>
<html>
<head>
    <title>Available Jobs</title>
</head>
<body>
    <h2>Available Jobs</h2>
    
    <% if ("true".equals(request.getParameter("applied"))) { %>
        <p style="color:green;">Application submitted successfully!</p>
    <% } else if ("already_applied".equals(request.getParameter("error"))) { %>
        <p style="color:red;">You have already applied for this job.</p>
    <% } %>

    <% if (jobs == null || jobs.isEmpty()) { %>
        <p>No jobs available at the moment.</p>
    <% } else { %>
        <table border="1" cellpadding="5">
            <tr>
                <th>Title</th>
                <th>Description</th>
                <th>Location</th>
                <th>Job Type</th>
                <th>Action</th>
            </tr>
            <% for (JobPosting job : jobs) { 
                boolean hasApplied = appService != null && appService.hasApplied(user.getId(), job.getId());
            %>
                <tr>
                    <td><%= job.getTitle() %></td>
                    <td><%= job.getDescription() %></td>
                    <td><%= job.getLocation() %></td>
                    <td><%= job.getJobType() %></td>
                    <td>
                        <form action="${pageContext.request.contextPath}/applications" method="post" style="margin:0;">
                            <input type="hidden" name="action" value="apply">
                            <input type="hidden" name="jobId" value="<%= job.getId() %>">
                            <% if (hasApplied) { %>
                                <button type="button" disabled>Already Applied</button>
                            <% } else { %>
                                <button type="submit">Apply</button>
                            <% } %>
                        </form>
                    </td>
                </tr>
            <% } %>
        </table>
    <% } %>

    <br>
    <a href="${pageContext.request.contextPath}/dashboard">Back to Dashboard</a>
</body>
</html>
