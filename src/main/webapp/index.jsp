<%@ page import="com.skillmatch.domain.User" %>
<%@ page import="com.skillmatch.domain.Role" %>
<%
    User user = (User) session.getAttribute("user");
    String contextPath = request.getContextPath();

    if (user == null) {
        response.sendRedirect(contextPath + "/login");
    } else if (user.getRole() == Role.NEWCOMER) {
        response.sendRedirect(contextPath + "/dashboard");
    } else if (user.getRole() == Role.COUNSELOR) {
        response.sendRedirect(contextPath + "/postings.jsp");
    } else {
        response.sendRedirect(contextPath + "/dashboard");
    }
%>
