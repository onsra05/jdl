package com.example.asdw.servlet;

import com.example.asdw.dao.DepartmentDAO;
import com.example.asdw.model.Departments;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.List;

@WebServlet("/departments")
public class DepartmentServlet extends HttpServlet {
    @Resource(name = "jdbc/employeedb")
    private DataSource dataSource;

    private DepartmentDAO departmentDAO;

    @Override
    public void init() {
        departmentDAO = new DepartmentDAO(dataSource);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Departments> departments = departmentDAO.getAllDepartments();
        req.setAttribute("departments", departments);
        req.getRequestDispatcher("department-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        Departments dept = new Departments();
        dept.setName(name);
        departmentDAO.save(dept);
        resp.sendRedirect("departments");
    }
}
