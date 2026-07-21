package com.employee.controller;

import java.io.IOException;
import java.util.List;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/SearchEmployeeServlet")
public class SearchEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;


    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {


        String keyword = request.getParameter("keyword");


        EmployeeDAO dao = new EmployeeDAO();


        List<Employee> list = dao.searchEmployee(keyword);


        request.setAttribute("employeeList", list);


        request.getRequestDispatcher("viewEmployees.jsp")
               .forward(request, response);

    }

}