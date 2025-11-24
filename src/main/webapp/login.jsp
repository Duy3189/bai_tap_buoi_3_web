<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Login</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .container { max-width: 400px; margin: 0 auto; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; }
        input[type="text"], input[type="password"] { 
            width: 100%; padding: 8px; border: 1px solid #ddd; 
        }
        button { 
            background: #007bff; color: white; padding: 10px 20px; 
            border: none; cursor: pointer; 
        }
        .error { color: red; margin-top: 10px; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Login</h2>
        <form action="login" method="post">
            <div class="form-group">
                <label>Username:</label>
                <input type="text" name="username" required>
            </div>
            <div class="form-group">
                <label>Password:</label>
                <input type="password" name="password" required>
            </div>
            <button type="submit">Login</button>
        </form>
        
        <c:if test="${not empty param.error}">
            <div class="error">
                <c:choose>
                    <c:when test="${param.error == 'invalid_credentials'}">
                        Invalid username or password!
                    </c:when>
                    <c:when test="${param.error == 'invalid_role'}">
                        Invalid user role!
                    </c:when>
                    <c:otherwise>
                        Login failed!
                    </c:otherwise>
                </c:choose>
            </div>
        </c:if>
    </div>
</body>
</html>