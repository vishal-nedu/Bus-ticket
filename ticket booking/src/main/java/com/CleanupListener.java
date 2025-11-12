package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;



@WebListener
public class CleanupListener implements ServletContextListener {
	private ScheduledExecutorService scheduler;
	
    public void contextInitialized(ServletContextEvent sce)  
    { 
         scheduler=Executors.newSingleThreadScheduledExecutor();
         scheduler.scheduleAtFixedRate(()->{
        	 try 
        	 {
        		 Connection con=null;
        	     PreparedStatement ps=null,ps1=null,ps2=null,ps3=null;
        	     ResultSet rs=null ,rs1=null;
        		 Class.forName("com.mysql.cj.jdbc.Driver");
        		 con= DriverManager.getConnection("jdbc:mysql://localhost:3306/bustickets?useSSL=false&serverTimezone=UTC","root","admin123");
        		 ps=con.prepareStatement("select trip_id,seat_id from seat_selection where status='HELD' and created_at < Now() - INTERVAL 4 MINUTE ");
        		 rs=ps.executeQuery();
        		 ps1=con.prepareStatement("update trip_seats set seat_status='Available' where trip_id=? and seat_id=?");
        		 while(rs.next())
        		 {
        			 String trip_id=rs.getString("trip_id");
        			 String seat=rs.getString("seat_id");
        			 ps1.setString(1, trip_id);
        			 ps1.setString(2, seat);
        			 ps1.executeUpdate();
        		 }
        		 ps2=con.prepareStatement("delete from seat_selection where status='HELD' and created_at< NOW() - INTERVAL 4 MINUTE");
        		 ps2.executeUpdate();
        	 }
        	 catch(Exception e)
        	 {
        		 e.printStackTrace();
        	 }
         },0, 1,TimeUnit.MINUTES);
    }


    public void contextDestroyed(ServletContextEvent sce) 
    { 
    	if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdown();
        }
    }

	
	
}
