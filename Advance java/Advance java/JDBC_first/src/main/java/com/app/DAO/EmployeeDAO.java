package com.app.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.text.html.HTMLDocument.HTMLReader.PreAction;

import com.app.Model.Employee;

public class EmployeeDAO {
	
	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver class found");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_demo","root","root");
		System.out.println("Connection Established");
		
		
		
		return con;
		
	}
	public static int saveEmployee(Employee e) throws ClassNotFoundException, SQLException {
		Connection con = getConnection();
		PreparedStatement pstmt = con.prepareStatement("insert into emp(empName, empPassword, empEmail, AgeGroup, Gender) values (?,?,?,?,?,?)");
		pstmt.setString(1, e.getEmpName());
		pstmt.setString(2, e.getEmpPassword());
		pstmt.setString(3, e.getEmpEmail());
		pstmt.setString(4, e.getAgeGroup());
		pstmt.setString(5, e.getGender());
		pstmt.setBoolean(6, true);
		
		int i = 0;
		try {
		i=pstmt.executeUpdate();
		System.out.println("i="+i);
		}
		catch (Exception ex) {
			// TODO: handle exception
			return 0;
		}
		
		return i;
		
	}
	
	public static boolean validate(Employee e) throws ClassNotFoundException, SQLException {
		
		Connection con = getConnection();
		PreparedStatement pstmt = con.prepareStatement("select * from emp where empName=? and empPassword=?");
		pstmt.setString(1, e.getEmpName());
		pstmt.setString(2, e.getEmpPassword());
		ResultSet rs = pstmt.executeQuery();
		boolean ans = rs.next();
		return ans;
		
	}

}
