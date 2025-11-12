package com;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

@WebServlet("/bookseat")
public class bookseat extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		 	response.setContentType("application/json");
		 	PrintWriter out=response.getWriter();
		 	 String seatid = request.getParameter("seatid");
		 	 String sessionid=request.getParameter("sessionid");
		 	 String trip_id=request.getParameter("trip_id");
		 	 System.out.println(seatid);
		 	System.out.println(trip_id);
		 	 Date now = new Date();
		     SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		      String date = formatter.format(now);
		 	 JSONObject json = new JSONObject();
	        Connection con=null;
	        PreparedStatement ps=null,ps1=null,ps2=null,ps3=null;
	        ResultSet rs=null ,rs1=null;
	        try
	        {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            con= DriverManager.getConnection("jdbc:mysql://localhost:3306/bustickets?useSSL=false&serverTimezone=UTC","root","admin123");
	        	ps=con.prepareStatement("select seat_status from trip_seats where seat_number=? and trip_id=?");
	        	ps.setString(1, seatid);
	        	ps.setString(2,trip_id);
	        	rs=ps.executeQuery();
	        	if(rs.next())
	        	{
	        		String status=rs.getString("seat_status");
	        		System.out.println(status);	        		
	        		if("Available".equals(status))
	        		{
	        			ps=con.prepareStatement("update trip_seats set seat_status='selected' where seat_number=? and trip_id=?");
	        			ps.setString(1,seatid);
	        			ps.setString(2, trip_id);
	        			ps.executeUpdate();
	        			ps1=con.prepareStatement("insert into seat_selection(session_id,trip_id,seat_id,booking_date) values(?,?,?,?)");
	        			ps1.setString(1, sessionid);
	        			ps1.setString(2, trip_id);
	        			ps1.setString(3,seatid);
	        			ps1.setString(4,date);
	        			ps1.executeUpdate();
	        			json.put("status", "selected");
	        		}
	        		else if("selected".equals(status))
	        		{
	        			ps2=con.prepareStatement("select session_id,trip_id,seat_id from seat_selection where session_id=? and seat_id=?and trip_id=?");
	        			ps2.setString(1, sessionid);
	        			ps2.setString(2, seatid);
	        			ps2.setString(3, trip_id);
	        			rs1=ps2.executeQuery();
	        			if(rs1.next())
	        			{
	        				ps3=con.prepareStatement("delete from seat_selection where session_id=? and seat_id=? and trip_id=?");
	        				ps3.setString(1, sessionid);
	        				ps3.setString(2, seatid);
	        				ps3.setString(3, trip_id);
	        				ps3.executeUpdate();
	        				ps=con.prepareStatement("update trip_seats set seat_status='Available' where seat_number=? and trip_id=?");
		        			ps.setString(1,seatid);
		        			ps.setString(2, trip_id);
		        			ps.executeUpdate();
		        			json.put("status", "Available");
	        				
	        			}
	        			else
	        			{

		        			json.put("status", "error");
	        			}
	        		}
	        		else if("booked".equals(status))
	        		{
	        			json.put("status", "error");
	        			
	        		}
	        				
	        	}
	        	else
	        	{
	        		json.put("status", "error");
	        	}
	        	
	 	       
	        }
	        catch(Exception e)
	        {
	        	e.printStackTrace();
	        	json.put("status", "error");
	        }
	        finally
	        {
	        	 try { if (rs != null) rs.close(); } catch (Exception e) {}
	             try { if (ps != null) ps.close(); } catch (Exception e) {}
	             try { if (con != null) con.close(); } catch (Exception e) {}
	        }
	        
	        out.print(json.toString());
	        out.flush();
	}

}
