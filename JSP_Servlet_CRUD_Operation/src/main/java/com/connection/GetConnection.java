package com.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnection {
	
	public static final String driver_Name="oracle.jdbc.driver.OracleDriver";
	public static final String driver_Url="jdbc:oracle:thin:@localhost:1521:xe";
	public static final String Username="system";
	public static final String Password="system";
	
	public static Connection getConnection() {
		
		Connection con=null;
		try {
			Class.forName(driver_Name);
			con=DriverManager.getConnection(driver_Url, Username, Password);
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		return con;
	}
	
}
