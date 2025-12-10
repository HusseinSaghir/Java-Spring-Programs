<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mortgage Calculator</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: Arial, sans-serif;
            padding: 20px;
            background-color: white;
        }
        
        .container {
            max-width: 600px;
            margin: 0 auto;
            
        }
        
        h1 {
            font-size: 24px;
            margin-bottom: 30px;
            color: #333;
        }
        
        
        .form-group {
            margin-bottom: 20px;
            display: flex;
            gap: 20px;
            align-items: center;
        }
        
        label {
            font-weight: bold;
            color: #333;
            width: 150px;
            text-align: right;
        }
        
        input[type="number"] {
            padding: 8px 12px;
            border: 1px solid #ddd;
            border-radius: 3px;
            font-size: 14px;
            width: 150px;
        }
        
        input[type="number"]:focus {
            outline: none;
            border-color: #333;
        }
        
        .button-group {
            margin-top: 30px;
            text-align: center;
        }
        
        button {
            padding: 10px 30px;
            margin: 0 10px;
            font-size: 14px;
            border: 1px solid #333;
            background: white;
            color: #333;
            border-radius: 3px;
            cursor: pointer;
        }
        
        button:hover {
            background: #f0f0f0;
        }
        
        .back-link {
            text-align: center;
            margin-top: 20px;
        }
        
        .back-link a {
            color: #0066cc;
            text-decoration: none;
            font-size: 14px;
        }
        
        .back-link a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Mortgage Calculator</h1>
        
        
        
        <form method="post" action="calculate">
            <div class="form-group">
                <label for="principal">Principal:</label>
                <input type="number" id="principal" name="principal" step="0.01" min="0" required>
            </div>
            
            <div class="form-group">
                <label for="downPayment">Down Payment:</label>
                <input type="number" id="downPayment" name="downPayment" step="0.01" min="0" required>
            </div>
            
            <div class="form-group">
                <label for="interestRate">Interest:</label>
                <input type="number" id="interestRate" name="interestRate" step="0.0001" min="0" max="100" required >
            </div>
            
            <div class="form-group">
                <label for="loanTerm">Loan Term:</label>
                <input type="number" id="loanTerm" name="loanTerm" step="1" min="1" required>
            </div>
            
            <div class="button-group">
                <button type="submit">Submit</button>
                <button type="reset">Clear</button>
            </div>
        </form>
        
        <div class="back-link">
            <a href="/">Back to Home</a>
        </div>
    </div>
</body>
</html>