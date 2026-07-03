<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.skillmatch.domain.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || user.getRole().name().equals("NEWCOMER")) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>
<html>
<head>
    <title>Create Job Posting</title>
    <style>
        .dynamic-list { margin-bottom: 20px; }
        .dynamic-item { margin-bottom: 5px; }
        .remove-btn { color: red; cursor: pointer; margin-left: 10px; }
        fieldset { margin-bottom: 20px; width: 50%; }
        label { display: inline-block; width: 120px; font-weight: bold; }
    </style>
    <script>
        function addItem(containerId, inputName) {
            const container = document.getElementById(containerId);
            const div = document.createElement("div");
            div.className = "dynamic-item";
            
            const input = document.createElement("input");
            input.type = "text";
            input.name = inputName;
            input.size = 30;
            input.required = true;
            
            const btn = document.createElement("button");
            btn.type = "button";
            btn.className = "remove-btn";
            btn.innerText = "Remove";
            btn.onclick = function() { container.removeChild(div); };
            
            div.appendChild(input);
            div.appendChild(btn);
            container.appendChild(div);
        }
        
        function removeExisting(btn) {
            btn.parentNode.parentNode.removeChild(btn.parentNode);
        }
    </script>
</head>
<body>
    <h2>Create New Job Posting</h2>

    <% if ("true".equals(request.getParameter("success"))) { %>
        <p style="color:green;">Job posting created successfully!</p>
    <% } %>
    <a href="${pageContext.request.contextPath}/clients">View Client Progress</a> | 
    <a href="${pageContext.request.contextPath}/analytics">View Analytics Dashboard</a> |
    <form action="${pageContext.request.contextPath}/logout" method="post" style="display:inline;">
        <button type="submit">Logout</button>
    </form>

    <form action="${pageContext.request.contextPath}/manage-jobs" method="post">
        <fieldset>
            <legend>Job Details</legend>
            <label>Title:</label>
            <input type="text" name="title" required><br><br>

            <label>Employer:</label>
            <input type="text" name="employer" required><br><br>

            <label>Location:</label>
            <input type="text" name="location" required><br><br>

            <label>Job Type:</label>
            <select name="jobType" required>
                <option value="Full-Time">Full-Time</option>
                <option value="Part-Time">Part-Time</option>
                <option value="Contract">Contract</option>
                <option value="Internship">Internship</option>
            </select><br><br>

            <label>Deadline:</label>
            <input type="date" name="deadline" required><br><br>

            <label>Description:</label><br>
            <textarea name="description" rows="5" cols="40" required></textarea>
        </fieldset>

        <fieldset>
            <legend>Requirements</legend>
            
            <div class="dynamic-list">
                <label><strong>Skills:</strong></label>
                <button type="button" onclick="addItem('skills-container', 'skills')">Add Skill</button>
                <div id="skills-container">
                    <div class="dynamic-item">
                        <input type="text" name="skills" size="30" required>
                    </div>
                </div>
            </div>

            <div class="dynamic-list">
                <label><strong>Languages:</strong></label>
                <button type="button" onclick="addItem('languages-container', 'languages')">Add Language</button>
                <div id="languages-container">
                    <div class="dynamic-item">
                        <input type="text" name="languages" size="30" required>
                    </div>
                </div>
            </div>
        </fieldset>

        <button type="submit">Create Job Posting</button>
    </form>

    <br>
    <a href="${pageContext.request.contextPath}/postings.jsp">Back to Counselor Panel</a>
</body>
</html>
