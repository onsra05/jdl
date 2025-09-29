package com.example.asdw.servlet;

import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.DataSource;
import java.io.IOException;
import java.sql.Connection;

@WebServlet("/testdb")
public class testdb extends HttpServlet {

    @Resource(name = "jdbc/employeedb")
    private DataSource dataSource;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (Connection conn = dataSource.getConnection()) {
            resp.getWriter().println("<h3>Kết nối thành công đến database!</h3>");
        } catch (Exception e) {
            resp.getWriter().println("<h3>Kết nối thất bại: " + e.getMessage() + "</h3>");
        }
    }

}
