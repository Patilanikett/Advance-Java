
package com.app.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import com.app.bean.Employee;

public class EmployeeDAO {

    // Database Connection
    public static Connection getConnection()
            throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        System.out.println("Driver class found");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jdbc_demo",
                "root",
                "root"
        );

        System.out.println("Connection Established");

        return con;
    }

    // Save Employee
    public static int saveEmployee(Employee e)
            throws ClassNotFoundException, SQLException {

        String sql = "INSERT INTO emp "
                + "(empName, empPassword, empEmail, AgeGroup, Gender) "
                + "VALUES (?, ?, ?, ?, ?)";

        	Connection con = getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, e.getEmpName());
            pstmt.setString(2, e.getEmpPassword());
            pstmt.setString(3, e.getEmpEmail());
            pstmt.setString(4, e.getAgeGroup());
            pstmt.setString(5, e.getGender());

            int i = pstmt.executeUpdate();
            System.out.println("Employee Saved = " + i);
            return i;
    }

    // Get All Employees
    public static List<Employee> getAllEmployee()
            throws SQLException, ClassNotFoundException {

        List<Employee> list = new ArrayList<>();

        String sql = "SELECT * FROM emp";

        	Connection con = getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Employee e = new Employee();

                e.setEmpId(rs.getInt("empId"));
                e.setEmpName(rs.getString("empName"));
                e.setEmpPassword(rs.getString("empPassword"));
                e.setEmpEmail(rs.getString("empEmail"));
                e.setAgeGroup(rs.getString("AgeGroup"));
                e.setGender(rs.getString("Gender"));

                list.add(e);
            
        }

        System.out.println(list);

        return list;
    }

    // Get Employee By ID
    public static Employee getEmployeeById(int id)
            throws ClassNotFoundException, SQLException {

        Employee e = null;

        String sql = "SELECT * FROM emp WHERE empId=?";

        try (Connection con = getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    e = new Employee();

                    e.setEmpId(rs.getInt("empId"));
                    e.setEmpName(rs.getString("empName"));
                    e.setEmpPassword(rs.getString("empPassword"));
                    e.setEmpEmail(rs.getString("empEmail"));
                    e.setAgeGroup(rs.getString("AgeGroup"));
                    e.setGender(rs.getString("Gender"));
                }
            }
        }

        return e;
    }


    public static boolean updateEmployee(Employee e)

            throws ClassNotFoundException, SQLException {

        String sql = "UPDATE emp SET empName=?, empPassword=?, "
                + "empEmail=?, Gender=?, AgeGroup=? "
                + "WHERE empId=?";

        try (Connection con = getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, e.getEmpName());
            pstmt.setString(2, e.getEmpPassword());
            pstmt.setString(3, e.getEmpEmail());
            pstmt.setString(4, e.getGender());
            pstmt.setString(5, e.getAgeGroup());
            pstmt.setInt(6, e.getEmpId());

            int i = pstmt.executeUpdate();

            if (i == 1) {
                return true;
            }

            return false;
        }
    }


    // Delete Employee
    public static boolean deleteEmployee(int id)
            throws ClassNotFoundException, SQLException {

        String sql = "DELETE FROM emp WHERE empId=?";

        try (Connection con = getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int i = pstmt.executeUpdate();

            return i > 0;
        }
    }
}
