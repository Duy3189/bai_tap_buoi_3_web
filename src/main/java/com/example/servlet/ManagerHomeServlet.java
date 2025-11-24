package com.example.servlet;

import com.example.model.Category;
import com.example.model.User;
import com.example.repository.CategoryRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/manager/home")
public class ManagerHomeServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        CategoryRepository categoryRepo = new CategoryRepository();
        
        try {
            List<Category> categories = categoryRepo.findByUserId(user.getId());
            request.setAttribute("categories", categories);
            request.getRequestDispatcher("/manager/home.jsp").forward(request, response);
        } finally {
            categoryRepo.close();
        }
    }
}