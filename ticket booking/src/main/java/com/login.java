package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class login extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private String user="user";
          
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String username=request.getParameter("user");
		String password=request.getParameter("password");
		Connection con=null;
		PreparedStatement ps=null;	
		ResultSet rs=null;
		PrintWriter out=null;
		try
		{
			 Class.forName("com.mysql.cj.jdbc.Driver");
	          con= DriverManager.getConnection("jdbc:mysql://localhost:3306/bustickets?useSSL=false&serverTimezone=UTC","root","admin123");
	          ps=con.prepareStatement("select *from users where user_name=? and password=?");
	          ps.setString(1,username);
	          ps.setString(2, password);
	          rs=ps.executeQuery();
	          if(rs.next())
	          {
	        	  HttpSession session =request.getSession();
	        	  session.setAttribute("username",username);
	        	  session.setAttribute("usertype",user);
	        	  request.getRequestDispatcher("userinfo.jsp").forward(request, response);
	        	  
	          }
	          else 
	          {
	        	  response.sendRedirect(request.getContextPath() + "/loginpage.jsp?error=1");
	        	  
	          }
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
	}

}
