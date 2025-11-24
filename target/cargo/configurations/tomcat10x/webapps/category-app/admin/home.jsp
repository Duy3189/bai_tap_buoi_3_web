<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.model.User, com.example.model.Category" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    List<Category> categories = (List<Category>) request.getAttribute("categories");
%>
<html>
<head>
    <title>Admin Home</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        table { width: 100%; border-collapse: collapse; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        .actions a { margin-right: 10px; text-decoration: none; }
        .btn { 
            background: #007bff; color: white; padding: 5px 10px; 
            text-decoration: none; border: none; cursor: pointer;
        }
        .btn-danger { background: #dc3545; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Welcome, <%= user.getFullName() %> (Admin)</h1>
        <a href="logout" class="btn btn-danger">Logout</a>
    </div>
    
    <h2>All Categories</h2>
    <a href="category/new" class="btn">Add New Category</a>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Description</th>
                <th>Created By</th>
                <th>Created At</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <% for (Category category : categories) { %>
            <tr>
                <td><%= category.getId() %></td>
                <td><%= category.getName() %></td>
                <td><%= category.getDescription() %></td>
                <td><%= category.getUser().getFullName() %></td>
                <td><%= category.getCreatedAt() %></td>
                <td class="actions">
                    <a href="category/view?id=<%= category.getId() %>">View</a>
                    <a href="category/edit?id=<%= category.getId() %>">Edit</a>
                    <a href="category/delete?id=<%= category.getId() %>" 
                       onclick="return confirm('Are you sure?')">Delete</a>
                </td>
            </tr>
            <% } %>
        </tbody>
    </table>
</body>
</html>