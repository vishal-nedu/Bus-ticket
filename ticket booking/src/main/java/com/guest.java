package com;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class guest
 */
@WebServlet("/guest")
public class guest extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private String user="guest";
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String name="GUESTID-"+generateid.generateRandomString(7);
		HttpSession session=request.getSession();
		session.setAttribute("usertype", user);
		session.setAttribute("username", name);	
		request.getRequestDispatcher("userinfo.jsp").forward(request, response);
	}


}
