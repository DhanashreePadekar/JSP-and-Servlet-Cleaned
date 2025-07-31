package com.dbconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.connection.GetConnection;
import com.example.Employee;

public class DBConnection_Fetch {

	public static List<Employee> FetchEmployeeDetails(){
		List<Employee> list = new ArrayList<>();
		Connection con=GetConnection.getConnection();
		try {
			PreparedStatement ps=con.prepareStatement("select * from Employee");
			
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				Employee emp=new Employee();
				emp.setId(rs.getString(1));
				emp.setName(rs.getString(2));
				emp.setPassword(rs.getString(3));
				
				list.add(emp);
			}
			
			System.out.println("Record Fetched Successfully");
			
			con.close();
			rs.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return list;
	}
	
}
