package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mysql.cj.protocol.Resultset;

@WebServlet("/bussearch")
public class bussearch extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String src=request.getParameter("source");
		String dest=request.getParameter("destination");
		String date=request.getParameter("date");
		System.out.println(src);
		System.out.println(dest);
		System.out.println(date);
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		HttpSession session=request.getSession();
		List<Bus> bs=new ArrayList<>();
		try
		{
			  Class.forName("com.mysql.cj.jdbc.Driver");
	          con= DriverManager.getConnection("jdbc:mysql://localhost:3306/bustickets?useSSL=false&serverTimezone=UTC","root","admin123");
	          ps=con.prepareStatement("SELECT b.bus_id, b.bus_name, b.company_name, b.source, b.destination,b.departure_time, b.arrival_time, b.duration, b.features,t.trip_id, b.ticket_price,COUNT(CASE WHEN ts.seat_status='Available' THEN 1 END) AS seats_available FROM buses b JOIN trips t ON t.bus_id = b.bus_id JOIN trip_seats ts ON ts.trip_id = t.trip_id WHERE b.source = ? AND b.destination = ? AND t.trip_date = ? GROUP BY t.trip_id, b.bus_id, b.bus_name, b.company_name, b.source, b.destination,b.departure_time, b.arrival_time, b.duration, b.features, b.ticket_price");
	          ps.setString(1,src);
	          ps.setString(2, dest);
	          ps.setString(3, date);          
	          rs=ps.executeQuery();
	          while(rs.next())
	          {
	        	  Bus b=new Bus();
	        	  b.setBus_id(rs.getString("bus_id"));
	        	  b.setBus_name(rs.getString("bus_name"));
	        	  b.setCompany_name(rs.getString("company_name"));
	        	  b.setSource(src);
	        	  b.setDestination(dest);
	        	  b.setDeparture_time(rs.getString("departure_time"));
	        	  b.setArrival_time(rs.getString("arrival_time"));
	        	  b.setDuration(rs.getString("duration"));
	        	  b.setSeats_availability(rs.getInt("seats_available"));
	        	  b.setTicket_price(rs.getString("ticket_price"));
	        	  b.setFeatures(rs.getString("features"));
	        	  b.setTrip_id(rs.getString("trip_id"));
	        	  bs.add(b);
	          }
	          for(Bus b:bs)
	          {
	        	  System.out.println(b);	         
	        }
	          String size=String.valueOf(bs.size());
	          request.setAttribute("size", size);
//	          request.setAttribute("source", src);
//	          request.setAttribute("destination", dest);
	          request.setAttribute("details", bs);
	          request.getRequestDispatcher("businfo.jsp").forward(request, response);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		  finally
	        {
	        	 try { if (rs != null) rs.close(); } catch (Exception e) {}
	             try { if (ps != null) ps.close(); } catch (Exception e) {}
	             try { if (con != null) con.close(); } catch (Exception e) {}
	        }
		
	}

	

}
