package com.employee.controller;

import java.io.IOException;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/EditEmployeeServlet")
public class EditEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;


    protected void doGet(HttpServletRequest request,
                        HttpServletResponse response)
            throws ServletException, IOException {


        int id = Integer.parseInt(request.getParameter("id"));


        EmployeeDAO dao = new EmployeeDAO();


        Employee emp = dao.getEmployeeById(id);


        request.setAttribute("employee", emp);


        request.getRequestDispatcher("EditEmployee.jsp")
               .forward(request, response);

    }

}