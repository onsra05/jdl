package com.example.asdw.dao;

import com.example.asdw.model.Departments;
import com.example.asdw.util.DBUtil;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {
    private DBUtil dbutil;

    public DepartmentDAO(DataSource dataSource) {
        dbutil = new DBUtil(dataSource);
    }

    public List<Departments> getAllDepartments() {
        List<Departments> list = new ArrayList<>();
        String sql = "SELECT * FROM departments";
        try (Connection conn = dbutil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Departments dept = new Departments(
                        rs.getInt("id"),
                        rs.getString("name")
                );
                list.add(dept);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void save(Departments dept) {
        String sql = "INSERT INTO departments(name) VALUES (?)";
        try (Connection conn = dbutil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dept.getName());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Thêm các phương thức update, delete nếu cần
}
