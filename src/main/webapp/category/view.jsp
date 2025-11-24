<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.model.Category" %>
<%
    Category category = (Category) request.getAttribute("category");
%>
<html>
<head>
    <title>View Category</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .category-details { background: #f8f9fa; padding: 20px; border-radius: 5px; }
        .btn { 
            background: #007bff; color: white; padding: 10px 20px; 
            text-decoration: none; border: none; cursor: pointer;
        }
        .btn-secondary { background: #6c757d; }
    </style>
</head>
<body>
    <h1>Category Details</h1>
    
    <div class="category-details">
        <p><strong>ID:</strong> <%= category.getId() %></p>
        <p><strong>Name:</strong> <%= category.getName() %></p>
        <p><strong>Description:</strong> <%= category.getDescription() %></p>
        <p><strong>Created At:</strong> <%= category.getCreatedAt() %></p>
        <p><strong>Created By:</strong> <%= category.getUser().getFullName() %></p>
    </div>
    
    <br>
    <a href="javascript:history.back()" class="btn btn-secondary">Back</a>
</body>
</html>