<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Checkout History</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 1200px;
            margin: 20px auto;
            padding: 0 20px;
            background: #f5f5f5;
        }
        
        h1 {
            color: #333;
            border-bottom: 2px solid #333;
            padding-bottom: 10px;
        }
        
        .customer-info {
            background: white;
            padding: 15px;
            margin-bottom: 20px;
            border: 1px solid #ddd;
        }
        
        a {
            color: #333;
            text-decoration: none;
            font-weight: bold;
        }
        
        a:hover {
            text-decoration: underline;
        }
        
        table {
            width: 100%;
            background: white;
            border-collapse: collapse;
            margin-top: 20px;
        }
        
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        
        th {
            background: #f0f0f0;
        }
        
        .no-history {
            text-align: center;
            padding: 40px;
            background: white;
            border: 1px solid #ddd;
        }
        
        button {
            padding: 8px 16px;
            margin: 5px;
            background: #333;
            color: white;
            border: none;
            cursor: pointer;
        }
        
        button:hover {
            background: #555;
        }
    </style>
</head>
<body>
    <h1>Checkout History</h1>
    
    <div class="customer-info">
        <strong>Customer:</strong> ${currentCustomer.firstName} ${currentCustomer.lastName}
        <a href="${pageContext.request.contextPath}/movie/home" style="margin-left: 20px;">← Back to Home</a>
    </div>
    
    <c:choose>
        <c:when test="${empty checkouts}">
            <div class="no-history">
                No checkout history found.
            </div>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>Movie Title</th>
                        <th>Checkout Date</th>
                        <th>Return Date</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${checkouts}" var="checkout">
                        <tr>
                            <td><strong>${checkout.movie.title}</strong></td>
                            <td>
                                <fmt:formatDate value="${checkout.checkoutDate}" pattern="MM/dd/yyyy HH:mm"/>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${checkout.returned}">
                                        <fmt:formatDate value="${checkout.returnDate}" pattern="MM/dd/yyyy HH:mm"/>
                                    </c:when>
                                    <c:otherwise>
                                        -
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                ${checkout.returned ? 'Returned' : 'Active'}
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</body>
</html>