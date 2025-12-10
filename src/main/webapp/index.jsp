<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Simple To-Do List</title>
</head>
<body>
    <h1>📋 My To-Do Items</h1>
    <p>Welcome to the basic Java web application built with Maven!</p>

    <c:choose>
        <c:when test="${not empty todos}">
            <ul>
                <c:forEach var="todo" items="${todos}">
                    <li>
                        <strong>${todo.description}</strong> - Due: ${todo.dueDate} 
                        <c:if test="${todo.completed}"> (DONE!)</c:if>
                    </li>
                </c:forEach>
            </ul>
        </c:when>
        <c:otherwise>
            <p>No To-Do items found. Time to relax!</p>
        </c:otherwise>
    </c:choose>
    
    <hr>
    <p><a href="about.jsp">Go to About Page</a></p>
</body>
</html>