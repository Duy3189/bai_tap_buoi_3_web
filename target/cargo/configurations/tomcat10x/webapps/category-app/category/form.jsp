<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.model.Category" %>
<%
    Category category = (Category) request.getAttribute("category");
    boolean isEdit = category != null && category.getId() != null;
%>
<html>
<head>
    <title><%= isEdit ? "Edit" : "Add" %> Category</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; }
        input[type="text"], textarea { 
            width: 100%; padding: 8px; border: 1px solid #ddd; 
        }
        textarea { height: 100px; }
        .btn { 
            background: #007bff; color: white; padding: 10px 20px; 
            text-decoration: none; border: none; cursor: pointer;
        }
        .btn-secondary { background: #6c757d; }
    </style>
</head>
<body>
    <h1><%= isEdit ? "Edit" : "Add" %> Category</h1>
    
    <form action="category/save" method="post">
        <% if (isEdit) { %>
            <input type="hidden" name="id" value="<%= category.getId() %>">
        <% } %>
        
        <div class="form-group">
            <label>Name:</label>
            <input type="text" name="name" value="<%= isEdit ? category.getName() : "" %>" required>
        </div>
        
        <div class="form-group">
            <label>Description:</label>
            <textarea name="description"><%= isEdit ? category.getDescription() : "" %></textarea>
        </div>
        
        <button type="submit" class="btn">Save</button>
        <a href="javascript:history.back()" class="btn btn-secondary">Cancel</a>
    </form>
</body>
</html>