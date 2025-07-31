package com.dbconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.connection.GetConnection;

public class DBConnection_Delete {

public static void DeleteEmployee(String id) {
		

		try {
			Connection con=GetConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("delete from Employee where id=?");
			ps.setString(1, id);
			ps.execute();
		
			System.out.println("Record deleted Successfully");
			
			con.close();
			ps.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
