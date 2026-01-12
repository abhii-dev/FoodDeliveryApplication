package com.jdbc.utility;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public class Dbconnection {
	private static final String URL  = "jdbc:mysql://localhost:3306/fooddelivery";
	private static final String name = "root";
	private static final String pass = "Abhi2504";
	public static Connection connection;
	
	
	public static Connection connectionTodb() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(URL, name, pass);
			System.out.println("Connected");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return connection;
		
	}
	
	

}
