package com.outbell.test;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/home") // Maps the servlet to the URL /home
public class HomeServlet extends HttpServlet {
    private TodoService todoService = new TodoService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Get data
        request.setAttribute("todos", todoService.getAllTodos());
        
        // 2. Forward to the JSP page (the view)
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}