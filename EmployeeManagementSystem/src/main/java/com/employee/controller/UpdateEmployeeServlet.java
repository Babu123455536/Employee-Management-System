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
import jakarta.servlet.http.Part;


@MultipartConfig
@WebServlet("/UpdateEmployeeServlet")
public class UpdateEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;


    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {


        Employee emp = new Employee();


        emp.setId(Integer.parseInt(request.getParameter("id")));

        emp.setName(request.getParameter("name"));

        emp.setEmail(request.getParameter("email"));

        emp.setMobile(request.getParameter("phone"));

        emp.setDepartment(request.getParameter("department"));

        emp.setSalary(Double.parseDouble(request.getParameter("salary")));

        emp.setPassword(request.getParameter("password"));



        // Photo Upload

        Part filePart = request.getPart("photo");


        if(filePart != null && filePart.getSize() > 0) {


            String fileName = Paths.get(filePart.getSubmittedFileName())
                    .getFileName()
                    .toString();



            String uploadPath = getServletContext().getRealPath("")
                    + File.separator + "uploads";



            File uploadDir = new File(uploadPath);



            if(!uploadDir.exists()) {

                uploadDir.mkdirs();

            }



            filePart.write(uploadPath + File.separator + fileName);



            emp.setPhoto(fileName);


        }
        else {


            EmployeeDAO dao = new EmployeeDAO();


            Employee oldEmp = dao.getEmployeeById(emp.getId());


            emp.setPhoto(oldEmp.getPhoto());


        }



        EmployeeDAO dao = new EmployeeDAO();


        boolean status = dao.updateEmployee(emp);



        if(status) {


            response.sendRedirect("ViewEmployeeServlet");


        }
        else {


            response.getWriter()
            .println("Update Failed");


        }


    }

}