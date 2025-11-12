package com;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Arrays;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/cancel")
public class cancel extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String user=request.getParameter("name");
		String mobile=request.getParameter("mobile");
		String ticket=request.getParameter("ticket");
		String trip=request.getParameter("trip");
		String date=request.getParameter("date");
		System.out.println(user);
		System.out.println(mobile);
		System.out.println(ticket);
		System.out.println(trip);
		Connection con=null;
		PreparedStatement ps1=null,ps2=null,ps3=null,ps4=null;
		ResultSet rs=null,rs1=null,rs2=null;
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bustickets?useSSL=false&serverTimezone=UTC","root","admin123");
			ps1=con.prepareStatement("select seats from bookings where username=? and ticket_id=?");
			ps1.setString(1, user);
			ps1.setString(2, ticket);
			rs=ps1.executeQuery();
			String seats="";
			if(rs.next())
			{
				seats=rs.getString("seats");
			}
	
			String[] seat=seats.split(" ");
			System.out.println(Arrays.toString(seat));
			ps2=con.prepareStatement("delete from seat_selection where trip_id=? and seat_id=?");
			ps3=con.prepareStatement("update trip_seats set seat_status='Available' where trip_id=? and seat_number=?");
			for(String s:seat)
			{
				ps2.setString(1, trip);
				ps2.setString(2, s);
				ps3.setString(1, trip);
				ps3.setString(2, s);
				ps2.executeUpdate();
				ps3.executeUpdate();
			}
			ps4=con.prepareStatement("delete from bookings where ticket_id=?");
			ps4.setString(1, ticket);
			ps4.executeUpdate();
			System.out.println("The ticket is cancelled");
			request.getRequestDispatcher("info.jsp").forward(request, response);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		
	}

}
