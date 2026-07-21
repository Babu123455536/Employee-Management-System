package com.employee.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;


@MultipartConfig
@WebServlet("/AddEmployeeServlet")
public class AddEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;


    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {


        Employee emp = new Employee();


        // Employee Details

        emp.setName(request.getParameter("name"));

        emp.setEmail(request.getParameter("email"));

        emp.setMobile(request.getParameter("phone"));

        emp.setDepartment(request.getParameter("department"));

        emp.setSalary(Double.parseDouble(request.getParameter("salary")));

        emp.setPassword(request.getParameter("password"));



        // Photo Upload

        Part filePart = request.getPart("photo");

        String fileName = "";


        if(filePart != null && filePart.getSize() > 0) {


            fileName = Paths.get(filePart.getSubmittedFileName())
                    .getFileName()
                    .toString();



            String uploadPath = getServletContext().getRealPath("")
                    + File.separator + "uploads";



            File uploadDir = new File(uploadPath);



            if(!uploadDir.exists()) {

                uploadDir.mkdirs();

            }



            filePart.write(uploadPath + File.separator + fileName);


        }


        emp.setPhoto(fileName);



        // Save Employee Data

        EmployeeDAO dao = new EmployeeDAO();


        boolean status = dao.addEmployee(emp);



        if(status) {


            HttpSession session = request.getSession();

            session.setAttribute("msg",
                    "Employee Added Successfully");


            response.sendRedirect("ViewEmployeeServlet");


        }
        else {


            response.getWriter()
            .println("<h3>Employee Not Added</h3>");

        }


    }

}