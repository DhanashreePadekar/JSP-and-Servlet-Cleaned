package com.cookie;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SecondServlet")
public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Cookie[] c=request.getCookies();
		PrintWriter out=response.getWriter();
		if(c!=null) {
			String s=c[0].getValue();
			System.out.println(s);
			if(s!=null) {
				out.println("This is Second Servlet");
			}
			else {
				out.println("Invalid request");
			}
		}
		else {
			out.println("Invalid request");
		}
	}

}
