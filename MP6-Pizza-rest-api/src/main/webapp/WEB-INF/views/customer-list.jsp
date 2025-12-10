<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Customer List</title>
</head>
<body>
    <h1>Customer Management</h1>
    
    <a href="${pageContext.request.contextPath}/pizza/home">Back to Home</a>
    
    <c:if test="${empty customers}">
        <p>No customers found.</p>
    </c:if>
    
    <c:if test="${not empty customers}">
        <table border="1">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>First Name</th>
                    <th>Last Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Address</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${customers}" var="customer">
                    <tr>
                        <td>${customer.id}</td>
                        <td>${customer.firstName}</td>
                        <td>${customer.lastName}</td>
                        <td>${customer.email}</td>
                        <td>${customer.phone}</td>
                        <td>${customer.address}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/pizza/customer/${customer.id}/orders">View Orders</a> |
                            <a href="${pageContext.request.contextPath}/pizza/customer/update/${customer.id}">Edit</a> |
                            <a href="${pageContext.request.contextPath}/pizza/customer/delete/${customer.id}" 
                               onclick="return confirm('Delete customer and all orders?')">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>
</body>
</html>