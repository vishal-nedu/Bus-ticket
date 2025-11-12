package com;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/booking")
public class booking extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
			String seats=request.getParameter("seats");
			String amount=request.getParameter("amount");
			String date=request.getParameter("date");
			String bus_id=request.getParameter("bus_id");
			String trip_id=request.getParameter("trip_id");
			String[] seatarr=seats.split(" ");
			HttpSession session=request.getSession();
			session.setAttribute("bus_id", bus_id);
			session.setAttribute("seats",seats);
			session.setAttribute("date", date);
			session.setAttribute("amount", amount);
			session.setAttribute("trip_id", trip_id); 
		    RequestDispatcher rd=request.getRequestDispatcher("loginpage.jsp");
		    rd.forward(request,response);     
		
	}

}
