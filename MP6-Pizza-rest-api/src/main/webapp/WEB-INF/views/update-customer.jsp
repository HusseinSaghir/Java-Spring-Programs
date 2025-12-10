<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Customer</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 50px;
            background-color: #f9f9f9;
        }
        .container {
            max-width: 600px;
            margin: 0 auto;
            background-color: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        h1 {
            color: #4CAF50;
            text-align: center;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #333;
        }
        input[type="text"],
        input[type="email"],
        input[type="tel"],
        textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
            box-sizing: border-box;
            font-size: 14px;
        }
        .button {
            background-color: #4CAF50;
            color: white;
            padding: 12px 30px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 16px;
            font-weight: bold;
            width: 100%;
            margin-top: 10px;
        }
        .button:hover {
            background-color: #45a049;
        }
        .back-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            color: #2196F3;
            text-decoration: none;
        }
        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Update Customer Information</h1>
        
        <form:form action="${pageContext.request.contextPath}/pizza/customer/processUpdate" modelAttribute="customer" method="post">
            
            <form:hidden path="id"/>
            
            <div class="form-group">
                <label for="firstName">First Name:</label>
                <form:input path="firstName" id="firstName" required="true"/>
            </div>
            
            <div class="form-group">
                <label for="lastName">Last Name:</label>
                <form:input path="lastName" id="lastName" required="true"/>
            </div>
            
            <div class="form-group">
                <label for="email">Email:</label>
                <form:input path="email" type="email" id="email" required="true"/>
            </div>
            
            <div class="form-group">
                <label for="phone">Phone:</label>
                <form:input path="phone" type="tel" id="phone" required="true"/>
            </div>
            
            <div class="form-group">
                <label for="address">Address:</label>
                <form:textarea path="address" id="address" rows="3" required="true"/>
            </div>
            
            <button type="submit" class="button">Update Customer</button>
        </form:form>
        
        <a href="${pageContext.request.contextPath}/pizza/customers" class="back-link">← Cancel and go back</a>
    </div>
</body>
</html>