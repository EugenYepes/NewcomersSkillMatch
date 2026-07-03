<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.skillmatch.domain.Profile" %>
<%@ page import="java.util.List" %>
<%
    Profile profile = (Profile) request.getAttribute("profile");
    String loc = "";
    if (profile != null && profile.getLocation() != null) {
        loc = profile.getLocation();
    }
%>
<html>
<head>
    <title>My Profile</title>
    <style>
        .dynamic-list { margin-bottom: 20px; }
        .dynamic-item { margin-bottom: 5px; }
        .remove-btn { color: red; cursor: pointer; margin-left: 10px; }
    </style>
    <script>
        function addItem(containerId, inputName) {
            const container = document.getElementById(containerId);
            const div = document.createElement("div");
            div.className = "dynamic-item";
            
            const input = document.createElement("input");
            input.type = "text";
            input.name = inputName;
            input.size = 40;
            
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
    <h2>My Profile</h2>

    <% if ("true".equals(request.getParameter("success"))) { %>
        <p style="color:green;">Profile updated successfully!</p>
    <% } %>

    <form action="${pageContext.request.contextPath}/profile" method="post" enctype="multipart/form-data">
        
        <div class="dynamic-list">
            <label><strong>Skills:</strong></label>
            <button type="button" onclick="addItem('skills-container', 'skills')">Add Skill</button>
            <div id="skills-container">
                <% if (profile != null && profile.getSkills() != null && !profile.getSkills().isEmpty()) { 
                    for (String skill : profile.getSkills()) { %>
                        <div class="dynamic-item">
                            <input type="text" name="skills" value="<%= skill %>" size="40">
                            <button type="button" class="remove-btn" onclick="removeExisting(this)">Remove</button>
                        </div>
                <%  }
                   } else { %>
                        <div class="dynamic-item">
                            <input type="text" name="skills" size="40">
                        </div>
                <% } %>
            </div>
        </div>

        <div class="dynamic-list">
            <label><strong>Education:</strong></label>
            <button type="button" onclick="addItem('education-container', 'education')">Add Education</button>
            <div id="education-container">
                <% if (profile != null && profile.getEducation() != null && !profile.getEducation().isEmpty()) { 
                    for (String edu : profile.getEducation()) { %>
                        <div class="dynamic-item">
                            <input type="text" name="education" value="<%= edu %>" size="40">
                            <button type="button" class="remove-btn" onclick="removeExisting(this)">Remove</button>
                        </div>
                <%  }
                   } else { %>
                        <div class="dynamic-item">
                            <input type="text" name="education" size="40">
                        </div>
                <% } %>
            </div>
        </div>

        <div class="dynamic-list">
            <label><strong>Languages:</strong></label>
            <button type="button" onclick="addItem('languages-container', 'languages')">Add Language</button>
            <div id="languages-container">
                <% if (profile != null && profile.getLanguages() != null && !profile.getLanguages().isEmpty()) { 
                    for (String lang : profile.getLanguages()) { %>
                        <div class="dynamic-item">
                            <input type="text" name="languages" value="<%= lang %>" size="40">
                            <button type="button" class="remove-btn" onclick="removeExisting(this)">Remove</button>
                        </div>
                <%  }
                   } else { %>
                        <div class="dynamic-item">
                            <input type="text" name="languages" size="40">
                        </div>
                <% } %>
            </div>
        </div>

        <div>
            <label><strong>Location:</strong></label><br>
            <input type="text" name="location" value="<%= loc %>" size="50"><br><br>
        </div>

        <div>
            <label><strong>Resume:</strong></label><br>
            <input type="file" name="resume" accept=".pdf,.doc,.docx"><br>
            <% if (profile != null && profile.getResumeBase64() != null && !profile.getResumeBase64().isEmpty()) { %>
                <p><em>You have already uploaded a resume. Uploading a new one will replace it.</em></p>
                <a href="data:application/octet-stream;base64,<%= profile.getResumeBase64() %>" download="resume">Download Existing Resume</a><br>
            <% } %>
            <br>
        </div>

        <button type="submit">Save Profile</button>
    </form>

    <br>
    <a href="${pageContext.request.contextPath}/dashboard">Back to Dashboard</a>
</body>
</html>
