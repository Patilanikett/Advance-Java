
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

    public static Connection getConnection()
            throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jdbc_demo",
                "root",
                "root"
        );

        return con;
    }

    public static int saveEmployee(Employee e)
            throws ClassNotFoundException, SQLException {

        String sql = "INSERT INTO emp "
                + "(empName, empPassword, empEmail, Gender, AgeGroup, termsAccepted) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, e.getEmpName());
            pstmt.setString(2, e.getEmpPassword());
            pstmt.setString(3, e.getEmpEmail());
            pstmt.setString(4, e.getGender());
            pstmt.setString(5, e.getAgeGroup());
            pstmt.setBoolean(6, e.isTermsAccepted());

            return pstmt.executeUpdate();
        }
    }

    public static List<Employee> getAllEmployee()
            throws ClassNotFoundException, SQLException {

        List<Employee> list = new ArrayList<>();

        String sql = "SELECT * FROM emp";

        try (Connection con = getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Employee e = new Employee();

                e.setEmpId(rs.getInt("empId"));
                e.setEmpName(rs.getString("empName"));
                e.setEmpPassword(rs.getString("empPassword"));
                e.setEmpEmail(rs.getString("empEmail"));
                e.setGender(rs.getString("Gender"));
                e.setAgeGroup(rs.getString("AgeGroup"));
                e.setTermsAccepted(rs.getBoolean("termsAccepted"));

                list.add(e);
            }
        }

        return list;
    }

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
                    e.setGender(rs.getString("Gender"));
                    e.setAgeGroup(rs.getString("AgeGroup"));
                    e.setTermsAccepted(rs.getBoolean("termsAccepted"));
                }
            }
        }

        return e;
    }

    public static boolean updateEmployee(Employee e)
            throws ClassNotFoundException, SQLException {

        String sql = "UPDATE emp SET empName=?, empPassword=?, "
                + "empEmail=?, Gender=?, AgeGroup=?, termsAccepted=? "
                + "WHERE empId=?";

        try (Connection con = getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, e.getEmpName());
            pstmt.setString(2, e.getEmpPassword());
            pstmt.setString(3, e.getEmpEmail());
            pstmt.setString(4, e.getGender());
            pstmt.setString(5, e.getAgeGroup());
            pstmt.setBoolean(6, e.isTermsAccepted());
            pstmt.setInt(7, e.getEmpId());

            return pstmt.executeUpdate() > 0;
        }
    }

    public static boolean deleteEmployee(int id)
            throws ClassNotFoundException, SQLException {

        String sql = "DELETE FROM emp WHERE empId=?";

        try (Connection con = getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            return pstmt.executeUpdate() > 0;
        }
    }
}
