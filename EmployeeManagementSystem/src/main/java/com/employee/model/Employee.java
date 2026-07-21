package com.employee.model;

public class Employee {

    private int id;
    private String name;
    private String email;
    private String mobile;
    private String department;
    private double salary;
    private String password;
    private String photo;
    public Employee() {
    }

    
    public Employee(int id, String name, String email, String mobile,
            String department, double salary,
            String password, String photo) {

this.id = id;
this.name = name;
this.email = email;
this.mobile = mobile;
this.department = department;
this.salary = salary;
this.password = password;
this.photo = photo;
} 
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    } 
    
    
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
    
    
    
    
}

