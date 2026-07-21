package com.employee.controller;

import java.io.IOException;

import com.employee.dao.EmployeeDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/DeleteEmployeeServlet")
public class DeleteEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;


    protected void doGet(HttpServletRequest request,
                        HttpServletResponse response)
            throws ServletException, IOException {


        int id = Integer.parseInt(request.getParameter("id"));


        EmployeeDAO dao = new EmployeeDAO();


        boolean status = dao.deleteEmployee(id);

        if(status) {

            request.getSession().setAttribute(
                "msg",
                "Employee Deleted Successfully"
            );

            response.sendRedirect("ViewEmployeeServlet");

        } else {

            request.getSession().setAttribute(
                "msg",
                "Employee Delete Failed"
            );

            response.sendRedirect("ViewEmployeeServlet");

        }
        
    }

}