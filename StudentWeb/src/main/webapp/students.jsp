<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Students</title>
</head>
<body>
    <!-- Part 3 - Q1 -->
    <h1>Student list</h1>

    <!-- Bonus Q1: EL - display the URL parameter "name" -->
    <h2>Parameter (EL)</h2>
    <p>name = ${param.name}</p>

    <!-- Bonus Q2: c:if with empty + c:out -->
    <h2>Parameter (JSTL)</h2>
    <c:if test="${empty param.name}">
        <p>No name was supplied. Try <code>/students?name=Ali</code></p>
    </c:if>
    <c:if test="${not empty param.name}">
        <p>Hello, <c:out value="${param.name}" />!</p>
    </c:if>

    <!-- Bonus Q3: c:forEach from 1 to 5 -->
    <h2>Numbers from 1 to 5</h2>
    <ul>
        <c:forEach var="i" begin="1" end="5">
            <li>${i}</li>
        </c:forEach>
    </ul>

    <!-- Bonus Q3: c:set -->
    <h2>Variable</h2>
    <c:set var="school" value="ISIMM" />
    <p>School: <c:out value="${school}" /></p>

    <p><a href="index.jsp">Back to home</a></p>
</body>
</html>
