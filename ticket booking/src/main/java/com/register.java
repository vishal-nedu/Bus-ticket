package com;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class register extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String username=request.getParameter("user");
		String mobile=request.getParameter("mobile");
		String email=request.getParameter("mail");
		String password=request.getParameter("ps");
		Connection con=null;
		PreparedStatement ps=null;
		try
		{
			  Class.forName("com.mysql.cj.jdbc.Driver");
	          con= DriverManager.getConnection("jdbc:mysql://localhost:3306/bustickets?useSSL=false&serverTimezone=UTC","root","admin123");
	          ps=con.prepareStatement("insert into users(user_name,user_number,user_email,password) values(?,?,?,?)");
	          ps.setString(1,username);
	          ps.setString(2, mobile);
	          ps.setString(3, email);
	          ps.setString(4, password);
	         int r=ps.executeUpdate();
	         if(r==1)
	         {
	        	  request.getRequestDispatcher("loginpage.jsp").forward(request, response);
	         }
	          
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
	}

}
