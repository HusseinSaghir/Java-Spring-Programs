<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Customer Form</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f5f5f5;
        }
        .container {
            max-width: 600px;
            margin: 0 auto;
            background-color: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        h1 {
            color: #333;
            text-align: center;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #555;
        }
        input[type="text"],
        input[type="email"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
            font-size: 14px;
        }
        input:focus {
            outline: none;
            border-color: #4CAF50;
        }
        .error {
            color: #f44336;
            font-size: 12px;
            margin-top: 5px;
        }
        .button-group {
            margin-top: 30px;
            text-align: center;
        }
        button {
            padding: 12px 30px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
            margin-right: 10px;
        }
        button:hover {
            background-color: #45a049;
        }
        .cancel-link {
            display: inline-block;
            padding: 12px 30px;
            background-color: #999;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }
        .cancel-link:hover {
            background-color: #888;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>${customer.id == null ? 'Add New Customer' : 'Update Customer'}</h1>
        
        <form:form method="POST" action="${pageContext.request.contextPath}/customers/save" modelAttribute="customer">
            <form:hidden path="id" />
            
            <div class="form-group">
                <label>First Name:</label>
                <form:input path="firstName" />
                <form:errors path="firstName" cssClass="error" />
            </div>

            <div class="form-group">
                <label>Last Name:</label>
                <form:input path="lastName" />
                <form:errors path="lastName" cssClass="error" />
            </div>

            <div class="form-group">
                <label>Email:</label>
                <form:input path="email" type="email" />
                <form:errors path="email" cssClass="error" />
            </div>

            <div class="form-group">
                <label>Phone:</label>
                <form:input path="phone" placeholder="(123) 456-7890" />
                <form:errors path="phone" cssClass="error" />
            </div>

            <div class="button-group">
                <button type="submit">Save Customer</button>
                <a href="${pageContext.request.contextPath}/customers" class="cancel-link">Cancel</a>
            </div>
        </form:form>
    </div>
</body>
</html>