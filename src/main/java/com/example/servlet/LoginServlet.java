package com.example.servlet;

import com.example.model.User;
import com.example.repository.UserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        UserRepository userRepo = new UserRepository();
        try {
            User user = userRepo.findByUsernameAndPassword(username, password);
            
            if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                
                // Redirect based on role
                switch (user.getRoleId()) {
                    case 1: // user
                        response.sendRedirect(request.getContextPath() + "/user/home");
                        break;
                    case 2: // manager
                        response.sendRedirect(request.getContextPath() + "/manager/home");
                        break;
                    case 3: // admin
                        response.sendRedirect(request.getContextPath() + "/admin/home");
                        break;
                    default:
                        response.sendRedirect(request.getContextPath() + "/login?error=invalid_role");
                }
            } else {
                response.sendRedirect(request.getContextPath() + "/login?error=invalid_credentials");
            }
        } finally {
            userRepo.close();
        }
    }
}