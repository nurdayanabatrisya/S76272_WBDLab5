package com.lab.controller;

import com.lab.bean.Employee;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "PayrollServlet", urlPatterns = {"/PayrollServlet"})
public class PayrollServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<Employee> employeeList = new ArrayList<>();

        // Populate 5 employees
        Employee e1 = new Employee();
        e1.setEmpId("E01"); e1.setName("Adam"); 
        e1.setDepartment("IT"); 
        e1.setBasicSalary(4500.00);
        
        Employee e2 = new Employee();
        e2.setEmpId("E02"); 
        e2.setName("Sarah"); 
        e2.setDepartment("HR"); 
        e2.setBasicSalary(2800.00);
        
        Employee e3 = new Employee();
        e3.setEmpId("E03"); 
        e3.setName("John"); 
        e3.setDepartment("Sales"); 
        e3.setBasicSalary(3200.00);
        
        Employee e4 = new Employee();
        e4.setEmpId("E04"); 
        e4.setName("Aisha"); 
        e4.setDepartment("Marketing"); 
        e4.setBasicSalary(2500.00);
        
        Employee e5 = new Employee();
        e5.setEmpId("E05"); 
        e5.setName("Lee"); 
        e5.setDepartment("Finance"); 
        e5.setBasicSalary(5000.00);

        employeeList.add(e1);
        employeeList.add(e2);
        employeeList.add(e3);
        employeeList.add(e4);
        employeeList.add(e5);

        // Share list to JSP
        request.setAttribute("employeeList", employeeList);

        // Forward request
        RequestDispatcher rd = request.getRequestDispatcher("payroll_view.jsp");
        rd.forward(request, response);
    }
}