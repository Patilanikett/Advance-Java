package com.app.dao;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.List;

import com.app.bean.Employee;

import java.util.ArrayList;
public class EmployeeDAO {
	
	
	public static Connection getConnection()throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root");
        return con;
	
	}
	
	public static int saveEmployee(Employee e)throws ClassNotFoundException,SQLException{
		Connection con = getConnection();
		
		PreparedStatement pstmt = con.prepareStatement("INSERT into emp(EmpName,EmpPassword,EmpEmail,Gender,AgeGroup)Values(?,?,?,?,?)");
		pstmt.setString(1, e.getEmpName());
		pstmt.setString(2, e.getEmpPass());
		pstmt.setString(3, e.getEmpEmail());
		pstmt.setString(4, e.getGender());
		pstmt.setString(5, e.getAgeGroup());
		
		int i = pstmt.executeUpdate();
		con.close();
		
		return i;
	}
	
	
	
	public static List<Employee> getAllEmployees()throws ClassNotFoundException, SQLException {
		Employee e = null;
		List<Employee>list = new ArrayList<Employee>();
		Connection con = getConnection();
		PreparedStatement pstmt = con.prepareStatement("select * from emp");
		ResultSet rs = pstmt.executeQuery();
		
		while(rs.next()) {
			e=new Employee();
			e.setEmpId(rs.getInt(1));
			e.setEmpName(rs.getString(2));
			e.setEmpPass(rs.getString(3));
			e.setEmpEmail(rs.getString(4));
			e.setGender(rs.getString(5));
			e.setAgeGroup(rs.getString(6));
			list.add(e);
		}
		System.out.print(list);
		return list;
	}
	
	public static Employee getEmployeeById(int id)throws ClassNotFoundException, SQLException{
		Connection con= getConnection();
		PreparedStatement pstmt = con.prepareStatement("select * from emp where empId=?");
		 pstmt.setInt(1, id);
		ResultSet rs = pstmt.executeQuery();
		if(rs.next()) {
		Employee e=new Employee();
		e.setEmpId(rs.getInt(1));
		e.setEmpName(rs.getString(2));
		e.setEmpPass(rs.getString(3));
		e.setEmpEmail(rs.getString(4));
		e.setGender(rs.getString(5));
		e.setAgeGroup(rs.getString(6));
		return e;
		
		}
		return null;
		
		
	}
	
	public static boolean updateEmployee(Employee e)throws ClassNotFoundException,SQLException{
		System.out.println("Update : "+e);
		Connection con = getConnection();
		PreparedStatement pstmt = con.prepareStatement("UPDATE emp set empName=?,empPassword=?,empEmail=?,"+"gender=?,ageGroup=? where empId=?");
		pstmt.setString(1,e.getEmpName());
		pstmt.setString(2,e.getEmpPass());
		pstmt.setString(3,e.getEmpEmail());
		pstmt.setString(4,e.getGender());
		pstmt.setString(5,e.getAgeGroup());
        pstmt.setInt(6,e.getEmpId());
        
        int i=pstmt.executeUpdate();
        pstmt.close();
        con.close();
        if(i==1)
        	return true;
        else
        	return false;
	}
	
	public static boolean deleteEmployee(Employee e)throws ClassNotFoundException,SQLException{
		Connection con = getConnection();
		PreparedStatement pstmt = con.prepareStatement("DELETE from emp where empId=?");
		pstmt.setInt(1,e.getEmpId());
		
		int i = pstmt.executeUpdate();
		 pstmt.close();
		    con.close();
		if(i==1)
			return true;
		else
			return false;
		
	}

}
