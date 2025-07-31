package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dbconnection.DBConnection_Delete;
import com.dbconnection.DBConnection_Fetch;
import com.dbconnection.DBConnection_Insert;
import com.example.Employee;

@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String Id=request.getParameter("id");
		System.out.println("Id>>"+Id);
		String Username=request.getParameter("user");
		System.out.println("Username>>"+Username);
		String Password=request.getParameter("pass");
		System.out.println("Password>>"+Password);
		
		/*Insert Logic
		 * Employee emp=new Employee();
		emp.setId(Id);
		emp.setName(Username);
		emp.setPassword(Password);
		
		DBConnection_Insert.getEmployeeDetails(emp);*/
		
		/*Fetch Logic
		 * PrintWriter out=response.getWriter();
		out.println("EmployeeList");
		List<Employee> emp=DBConnection_Fetch.FetchEmployeeDetails();
		for(Employee e:emp) {
			out.print(e.getId()+"  ");
			out.print(e.getName()+"  ");
			out.print(e.getPassword()+"  ");
			out.println();
		}*/
		
		DBConnection_Delete.DeleteEmployee("2");
	}

}
