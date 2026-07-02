<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.skillmatch.domain.User" %>
<%@ page import="com.skillmatch.domain.JobPosting" %>
<%@ page import="java.util.List" %>
<%
    List<User> newcomers = (List<User>) request.getAttribute("newcomers");
    List<JobPosting> recommendations = (List<JobPosting>) request.getAttribute("recommendations");
%>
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
                <% if (newcomers != null) {
                    for (User newcomer : newcomers) {
                        String selected = (request.getParameter("targetUserId") != null && request.getParameter("targetUserId").equals(String.valueOf(newcomer.getId()))) ? "selected" : "";
                %>
                        <option value="<%= newcomer.getId() %>" <%= selected %>><%= newcomer.getName() %> (<%= newcomer.getEmail() %>)</option>
                <%  } 
                   } %>
            </select>
        </fieldset>

        <fieldset>
            <legend>Strategy & Filters</legend>
            
            <label>Strategy:</label>
            <select name="strategy">
                <option value="SKILL" <%= "SKILL".equals(request.getParameter("strategy")) ? "selected" : "" %>>Skill-Based</option>
                <option value="LOCATION" <%= "LOCATION".equals(request.getParameter("strategy")) ? "selected" : "" %>>Location-Based</option>
            </select><br><br>

            <label>Filter Location:</label>
            <input type="text" name="location" value="<%= request.getParameter("location") != null ? request.getParameter("location") : "" %>"><br><br>

            <label>Filter Job Type:</label>
            <input type="text" name="jobType" value="<%= request.getParameter("jobType") != null ? request.getParameter("jobType") : "" %>"><br><br>
            
            <label>Filter Language:</label>
            <input type="text" name="language" value="<%= request.getParameter("language") != null ? request.getParameter("language") : "" %>"><br><br>
        </fieldset>
        
        <button type="submit">Generate Recommendations</button>
    </form>

    <hr>
    
    <h3>Results</h3>
    <% if (recommendations != null) { 
        if (recommendations.isEmpty()) { %>
            <p>No matching jobs found.</p>
    <%  } else { %>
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
                <% for (JobPosting job : recommendations) { %>
                    <tr>
                        <td><%= job.getId() %></td>
                        <td><%= job.getTitle() %></td>
                        <td><%= job.getDescription() %></td>
                        <td><%= job.getLocation() %></td>
                        <td><%= job.getJobType() %></td>
                        <td><%= job.getRequiredSkills() != null ? String.join(", ", job.getRequiredSkills()) : "" %></td>
                        <td><%= job.getRequiredLanguages() != null ? String.join(", ", job.getRequiredLanguages()) : "" %></td>
                    </tr>
                <% } %>
            </table>
    <%  }
       } else { %>
        <p>Please select a Newcomer and execute the engine.</p>
    <% } %>

    <br>
    <a href="${pageContext.request.contextPath}/postings.jsp">Back to Panel</a>
</body>
</html>
