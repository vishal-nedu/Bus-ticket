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
import javax.servlet.http.HttpSession;

@WebServlet("/payment")
public class payment extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("user");
		String mobile=request.getParameter("mobile");
		String mail=request.getParameter("mail");
		HttpSession session=request.getSession();
		String usertype=(String)session.getAttribute("usertype");
		String seats=(String) session.getAttribute("seats");
		String amount=(String)session.getAttribute("amount");
		String date=(String)session.getAttribute("date");
		String bus_id=(String)session.getAttribute("bus_id");
		String ticket_id=generateid.generateRandomuserString(8);
		String trip_id=(String) session.getAttribute("trip_id");
		String sessionid=session.getId();
		Connection con=null;
		Bus bus=null;
		PreparedStatement ps1=null,ps2=null,ps3=null,ps4=null;
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bustickets?useSSL=false&serverTimezone=UTC","root","admin123");
			con.setAutoCommit(false);
			ps1=con.prepareStatement("insert into bookings(usertype,ticket_id,username,mobile,email,seats,amount) values(?,?,?,?,?,?,?)");
			ps1.setString(1, usertype);
			ps1.setString(2, ticket_id);
			ps1.setString(3, name);
			ps1.setString(4, mobile);
			ps1.setString(5, mail);
			ps1.setString(6, seats);
			ps1.setString(7, amount);
			ps1.executeUpdate(); 
			ps2=con.prepareStatement("update trip_seats set seat_status='booked' where seat_number=? and trip_id=?");
			String[] seatarr=seats.split(" ");
			for(String seat:seatarr)
			{
				ps2.setString(1, seat);
				ps2.setString(2, trip_id);
				ps2.executeUpdate();
			}
			 ps4=con.prepareStatement("update seat_selection set  status='CONFIRMED' where session_id=? and seat_id=? and trip_id=? ");
	         for(String seat:seatarr)
	         {
	        	 ps4.setString(1, sessionid);
	        	 ps4.setString(2, seat);
	        	 ps4.setString(3, trip_id);
	        	 ps4.executeUpdate();
	         }
			ps3=con.prepareStatement("select bus_name,company_name,source,destination,departure_time,arrival_time,duration from buses where bus_id=?");
			ps3.setString(1, bus_id);
			ResultSet rs=ps3.executeQuery();
			while(rs.next())
			{
				bus=new Bus();
				bus.setBus_name(rs.getString("bus_name"));
				bus.setCompany_name(rs.getString("company_name"));
				bus.setSource(rs.getString("source"));
				bus.setDestination(rs.getString("destination"));
				bus.setDeparture_time(rs.getString("departure_time"));
				bus.setArrival_time(rs.getString("arrival_time"));
				bus.setDuration(rs.getString("duration"));
				
			}
			con.commit();
			request.setAttribute("trip_id", trip_id);
			request.setAttribute("ticket_id", ticket_id);
			request.setAttribute("username", name);
			request.setAttribute("bus", bus);
			request.getRequestDispatcher("ticket.jsp").forward(request, response);
		}
		catch(Exception e)
		{
			if(con!=null)
			{
				try
				{
					con.rollback();
				}
				catch(Exception ex)
				{
					response.sendRedirect("PaymentFailed.jsp");
				}
			}
			
		}
		finally
		{
			try
			{
				if(ps1!=null)
				{
					ps1.close();
				}
				if(ps2!=null)
				{
					ps2.close();
				}
				if(con!=null)
				{
					con.close();
				}
				
			}
			catch(Exception ex)
			{
				ex.printStackTrace();
				
			}
		}
	}

}
