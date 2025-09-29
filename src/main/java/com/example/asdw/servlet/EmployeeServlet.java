package com.example.asdw.servlet;

import com.example.asdw.dao.EmployeeDAO;
import com.example.asdw.model.Employees;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.List;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {
    @Resource(name = "jdbc/employeedb")
    private DataSource dataSource;

    private EmployeeDAO employeeDAO;

    @Override
    public void init() {
        employeeDAO = new EmployeeDAO(dataSource);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String deptIdStr = req.getParameter("deptId");
        int deptId = Integer.parseInt(deptIdStr);
        List<Employees> employees = employeeDAO.getAllByDepartment(deptId);
        req.setAttribute("employees", employees);
        req.getRequestDispatcher("employee-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        double salary = Double.parseDouble(req.getParameter("salary"));
        int deptId = Integer.parseInt(req.getParameter("departmentId"));
        System.out.println("deptId = " + deptId);

        Employees emp = new Employees(name, deptId, salary);
        employeeDAO.save(emp);
        resp.sendRedirect("employees?deptId=" + deptId);
    }
}
