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

@WebServlet("/category/*")
public class CategoryServlet extends HttpServlet {
    
    private CategoryRepository categoryRepo;
    
    @Override
    public void init() throws ServletException {
        categoryRepo = new CategoryRepository();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getPathInfo();
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        
        try {
            if (action == null || action.equals("/list")) {
                // Handle list action
                response.sendRedirect(resolveHomeUrl(request, user.getRoleId()));
            } else if (action.equals("/new")) {
                request.getRequestDispatcher("/category/form.jsp").forward(request, response);
            } else if (action.equals("/edit")) {
                String idParam = request.getParameter("id");
                if (idParam != null) {
                    Long id = Long.parseLong(idParam);
                    Category category = categoryRepo.findById(id);
                    
                    // Check ownership for user and manager roles
                    if (user.getRoleId() == 1 || user.getRoleId() == 2) {
                        if (!categoryRepo.isOwner(id, user.getId())) {
                            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
                            return;
                        }
                    }
                    
                    request.setAttribute("category", category);
                    request.getRequestDispatcher("/category/form.jsp").forward(request, response);
                }
            } else if (action.equals("/view")) {
                String idParam = request.getParameter("id");
                if (idParam != null) {
                    Long id = Long.parseLong(idParam);
                    Category category = categoryRepo.findById(id);
                    
                    // Check ownership for user and manager roles
                    if (user.getRoleId() == 1 || user.getRoleId() == 2) {
                        if (!categoryRepo.isOwner(id, user.getId())) {
                            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
                            return;
                        }
                    }
                    
                    request.setAttribute("category", category);
                    request.getRequestDispatcher("/category/view.jsp").forward(request, response);
                }
            } else if (action.equals("/delete")) {
                String idParam = request.getParameter("id");
                if (idParam != null) {
                    Long id = Long.parseLong(idParam);
                    
                    // Check ownership for user and manager roles
                    if (user.getRoleId() == 1 || user.getRoleId() == 2) {
                        if (!categoryRepo.isOwner(id, user.getId())) {
                            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
                            return;
                        }
                    }
                    
                    categoryRepo.delete(id);
                    response.sendRedirect(resolveHomeUrl(request, user.getRoleId()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getPathInfo();
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        
        try {
            if (action == null || action.equals("/save")) {
                String idParam = request.getParameter("id");
                String name = request.getParameter("name");
                String description = request.getParameter("description");
                
                Category category;
                if (idParam == null || idParam.isEmpty()) {
                    // Create new category
                    category = new Category(name, description, user);
                } else {
                    // Update existing category
                    Long id = Long.parseLong(idParam);
                    category = categoryRepo.findById(id);
                    
                    // Check ownership for user and manager roles
                    if (user.getRoleId() == 1 || user.getRoleId() == 2) {
                        if (!categoryRepo.isOwner(id, user.getId())) {
                            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
                            return;
                        }
                    }
                    
                    category.setName(name);
                    category.setDescription(description);
                }
                
                categoryRepo.save(category);
                response.sendRedirect(resolveHomeUrl(request, user.getRoleId()));
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
    
    private String getHomeUrl(Integer roleId) {
        switch (roleId) {
            case 1: return "/user/home";
            case 2: return "/manager/home";
            case 3: return "/admin/home";
            default: return "/login";
        }
    }
    
    private String resolveHomeUrl(HttpServletRequest request, Integer roleId) {
        return request.getContextPath() + getHomeUrl(roleId);
    }
    
    @Override
    public void destroy() {
        if (categoryRepo != null) {
            categoryRepo.close();
        }
    }
}