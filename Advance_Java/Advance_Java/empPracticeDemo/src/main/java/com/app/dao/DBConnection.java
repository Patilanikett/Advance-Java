package com.app.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection getConnection() throws Exception{
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db","root","root");
		return con;
	}
	
	public static void main(String args[]) {
		try {
			 Connection con = getConnection();
			 System.out.println("Database connected successfull!!!!!!!!!");
			con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
