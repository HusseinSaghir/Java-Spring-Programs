<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mortgage Calculator - Results</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: Arial, sans-serif;
            padding: 20px;
            background-color: #f5f5f5;
        }
        
        .container {
            max-width: 800px;
            margin: 0 auto;
            background: white;
            padding: 30px;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        
        h1 {
            font-size: 24px;
            margin-bottom: 20px;
            color: #333;
        }
        
        .input-summary {
            margin-bottom: 30px;
            padding-bottom: 20px;
            border-bottom: 1px solid #ddd;
        }
        
        .summary-row {
            display: flex;
            gap: 40px;
            margin-bottom: 10px;
        }
        
        .summary-item {
            display: flex;
            gap: 20px;
        }
        
        .summary-label {
            font-weight: bold;
            color: #333;
            width: 150px;
            text-align: right;
        }
        
        .summary-value {
            color: #333;
            width: 120px;
        }
        
        .monthly-payment {
            font-size: 18px;
            font-weight: bold;
            color: #333;
            margin-bottom: 10px;
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        
        th {
            background-color: #f0f0f0;
            border: 1px solid #ddd;
            padding: 12px;
            text-align: right;
            font-weight: bold;
            color: #333;
        }
        
        th:first-child {
            text-align: center;
        }
        
        td {
            border: 1px solid #ddd;
            padding: 10px 12px;
            text-align: right;
            color: #333;
        }
        
        td:first-child {
            text-align: center;
        }
        
        tbody tr:nth-child(even) {
            background-color: #f9f9f9;
        }
        
        tbody tr:hover {
            background-color: #f0f0f0;
        }
        
        .button-group {
            margin-top: 30px;
            text-align: center;
        }
        
        a, button {
            padding: 10px 30px;
            margin: 0 10px;
            font-size: 14px;
            border: 1px solid #333;
            background: white;
            color: #333;
            border-radius: 3px;
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
        }
        
        a:hover, button:hover {
            background: #f0f0f0;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Monthly Amortization Schedule</h1>
        
        <div class="input-summary">
            <div class="summary-row">
                <div class="summary-item">
                    <div class="summary-label">Principal:</div>
                    <div class="summary-value">$<fmt:formatNumber value="${principal}" pattern="0.00" /></div>
                </div>
                <div class="summary-item">
                    <div class="summary-label">Down Payment:</div>
                    <div class="summary-value">$<fmt:formatNumber value="${downPayment}" pattern="0.00" /></div>
                </div>
            </div>
            <div class="summary-row">
                <div class="summary-item">
                    <div class="summary-label">Interest:</div>
                    <div class="summary-value"><fmt:formatNumber value="${interestRate * 100}" pattern="0.00" />%</div>
                </div>
                <div class="summary-item">
                    <div class="summary-label">Loan Term:</div>
                    <div class="summary-value">${loanTerm} Years</div>
                </div>
            </div>
            
            <div class="monthly-payment" style="margin-top: 15px;">
                Monthly Payment: $<fmt:formatNumber value="${monthlyPayment}" pattern="0.00" />
            </div>
        </div>
        
        <table>
            <thead>
                <tr>
                    <th>Payment No.</th>
                    <th>Principal Paid</th>
                    <th>Interest Paid</th>
                    <th>Outstanding Balance</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="payment" items="${schedule}">
                    <tr>
                        <td>${payment.paymentNumber}</td>
                        <td>$<fmt:formatNumber value="${payment.principalPaid}" pattern="0.00" /></td>
                        <td>$<fmt:formatNumber value="${payment.interestPaid}" pattern="0.00" /></td>
                        <td>$<fmt:formatNumber value="${payment.outstandingBalance}" pattern="0.00" /></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        

    </div>
</body>
</html>