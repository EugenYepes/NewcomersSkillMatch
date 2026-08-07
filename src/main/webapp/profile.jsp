<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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

    <c:if test="${param.success eq 'true'}">
        <p style="color:green;">Profile updated successfully!</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/profile" method="post" enctype="multipart/form-data">

        <div class="dynamic-list">
            <label><strong>Skills:</strong></label>
            <button type="button" onclick="addItem('skills-container', 'skills')">Add Skill</button>
            <div id="skills-container">
                <c:choose>
                    <c:when test="${not empty requestScope.profile.skills}">
                        <c:forEach var="skill" items="${requestScope.profile.skills}">
                            <div class="dynamic-item">
                                <input type="text" name="skills" value="<c:out value='${skill}'/>" size="40">
                                <button type="button" class="remove-btn" onclick="removeExisting(this)">Remove</button>
                            </div>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <div class="dynamic-item">
                            <input type="text" name="skills" size="40">
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <div class="dynamic-list">
            <label><strong>Education:</strong></label>
            <button type="button" onclick="addItem('education-container', 'education')">Add Education</button>
            <div id="education-container">
                <c:choose>
                    <c:when test="${not empty requestScope.profile.education}">
                        <c:forEach var="edu" items="${requestScope.profile.education}">
                            <div class="dynamic-item">
                                <input type="text" name="education" value="<c:out value='${edu}'/>" size="40">
                                <button type="button" class="remove-btn" onclick="removeExisting(this)">Remove</button>
                            </div>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <div class="dynamic-item">
                            <input type="text" name="education" size="40">
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <div class="dynamic-list">
            <label><strong>Languages:</strong></label>
            <button type="button" onclick="addItem('languages-container', 'languages')">Add Language</button>
            <div id="languages-container">
                <c:choose>
                    <c:when test="${not empty requestScope.profile.languages}">
                        <c:forEach var="lang" items="${requestScope.profile.languages}">
                            <div class="dynamic-item">
                                <input type="text" name="languages" value="<c:out value='${lang}'/>" size="40">
                                <button type="button" class="remove-btn" onclick="removeExisting(this)">Remove</button>
                            </div>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <div class="dynamic-item">
                            <input type="text" name="languages" size="40">
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <div>
            <label><strong>Location:</strong></label><br>
            <input type="text" name="location" value="<c:out value='${requestScope.profile.location}'/>" size="50"><br><br>
        </div>

        <div>
            <label><strong>Resume:</strong></label><br>
            <input type="file" name="resume" accept=".pdf,.doc,.docx"><br>
            <c:if test="${not empty requestScope.profile.resumeBase64}">
                <p><em>You have already uploaded a resume. Uploading a new one will replace it.</em></p>
                <a href="data:application/octet-stream;base64,${requestScope.profile.resumeBase64}" download="resume">Download Existing Resume</a><br>
            </c:if>
            <br>
        </div>

        <button type="submit">Save Profile</button>
    </form>

    <br>
    <a href="${pageContext.request.contextPath}/dashboard">Back to Dashboard</a>
</body>
</html>
