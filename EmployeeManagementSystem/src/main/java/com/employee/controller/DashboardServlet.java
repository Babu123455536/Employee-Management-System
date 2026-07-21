package com.employee.controller;

import java.io.IOException;

import com.employee.dao.DashboardDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public DashboardServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        DashboardDAO dao = new DashboardDAO();

        int totalEmployees = dao.getTotalEmployees();
        int totalDepartments = dao.getDepartmentCount();
        double totalSalary = dao.getTotalSalary();

        request.setAttribute("totalEmployees", totalEmployees);
        request.setAttribute("totalDepartments", totalDepartments);
        request.setAttribute("totalSalary", totalSalary);

        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
}