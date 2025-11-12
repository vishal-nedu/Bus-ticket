package com;

import java.io.IOException;

import java.io.PrintWriter;
import java.time.LocalDate;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebFilter("/bussearch")

public class date extends HttpFilter implements Filter {
       
 
   
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException 
	{
		HttpServletRequest req=(HttpServletRequest) request;
		
		HttpServletResponse res=(HttpServletResponse) response;
		String source=req.getParameter("source");
		String destination=req.getParameter("destination");
		String src = source.trim().substring(0,1).toUpperCase() + source.trim().substring(1).toLowerCase();
		String dest = destination.trim().substring(0,1).toUpperCase() + destination.trim().substring(1).toLowerCase();
		String date=req.getParameter("date");
		System.out.println("Inside date filter"+src);
		System.out.println(dest);
		LocalDate a=LocalDate.now();
		LocalDate in=LocalDate.parse(date);
		if(src.equals(dest))
		{
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.println("<script type='text/javascript'>");
		    out.println("alert('Please enter the valid source and destination!');");
		    out.println("window.location='srcdest.jsp';");
		    out.println("</script>");
		    return;
		}
		if(in.isBefore(a))
		{
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.println("<script type='text/javascript'>");
		    out.println("alert('Please select a valid date!');");
		    out.println("window.location='srcdest.jsp';");
		    out.println("</script>");
		}
		else
		{
			req.setAttribute("source", src);
			req.setAttribute("destination", dest);
			req.setAttribute("date", date);
			chain.doFilter(req, res);
			
		}
	
	}
}
