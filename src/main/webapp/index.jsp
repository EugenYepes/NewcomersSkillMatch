<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- Smart entry point: redirect based on role, or to login if not authenticated --%>
<c:choose>
    <c:when test="${sessionScope.user == null}">
        <c:redirect url="/login"/>
    </c:when>
    <c:when test="${sessionScope.user.role.name() == 'COUNSELOR'}">
        <c:redirect url="/postings"/>
    </c:when>
    <c:otherwise>
        <c:redirect url="/dashboard"/>
    </c:otherwise>
</c:choose>
