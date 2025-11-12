package com;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/seatinglayout")
public class seatinglayout extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		  String bus_id=(String) request.getParameter("bus_id"); 
		  String date=request.getParameter("date");
		  String price=request.getParameter("ticket_price");
		  String trip_id=request.getParameter("trip_id");
		  System.out.println("Inside seatlayout "+trip_id);
		  	String sql="select seat_number,seat_status from trip_seats where trip_id=?";
	        String url="jdbc:mysql://localhost:3306/bustickets?useSSL=false&serverTimezone=UTC";
	        String user="root";
	        String password="admin123";
	        HashMap<String,String> seats=new HashMap<>();
	        try
	        {
	        	Class.forName("com.mysql.cj.jdbc.Driver");
	        	Connection con= DriverManager.getConnection(url,user,password);
	 	        PreparedStatement ps= con.prepareStatement(sql);
	 	        ps.setString(1, trip_id);
	 	        ResultSet rs= ps.executeQuery();
	 	        while(rs.next())
	 	        {
	 	        	String seatId = rs.getString("seat_number");
	 	        	String status = rs.getString("seat_status");
	 	        	System.out.println(seatId);
	 	           	System.out.println(status);
	 	        	seats.put(seatId, status);
	 	        }
	        }
	        catch(SQLException | ClassNotFoundException e)
	        {
	        	e.printStackTrace();	        
	        }
	        request.setAttribute("trip_id",trip_id);
	        request.setAttribute("bus_id", bus_id);
	        request.setAttribute("date", date);
	        request.setAttribute("price",price);
	        request.setAttribute("seats", seats);
	        RequestDispatcher rd=request.getRequestDispatcher("seatlayout.jsp");
	        rd.forward(request, response);
	}

}
