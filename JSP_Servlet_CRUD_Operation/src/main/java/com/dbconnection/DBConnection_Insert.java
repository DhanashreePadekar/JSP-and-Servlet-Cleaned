package com.dbconnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.connection.*;
import com.example.*;
public class DBConnection_Insert {

	public static void getEmployeeDetails(Employee employee) {
		
		Connection con=GetConnection.getConnection();
		
		try {
			PreparedStatement ps=con.prepareStatement("insert into employee values(?,?,?)");
			ps.setString(1, employee.getId());
			ps.setString(2, employee.getName());
			ps.setString(3, employee.getPassword());
			
			ps.executeUpdate();
			
			System.out.println("Record inserted Successfully");
			
			con.close();
			ps.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
}
