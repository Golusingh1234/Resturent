 package com.res.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.res.service.contactserviceImp;


@WebServlet("/contactServlet")

public class ContactServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
    private String result;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	   
		HttpSession session = request.getSession();
		
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String subject = request.getParameter("subject");
		String message = request.getParameter("message");
		
	    contactserviceImp contactserviceImpl = new contactserviceImp();
	    result = contactserviceImpl.contactService1(name, email, subject, message);
	    System.out.println(result);
	    
	    if(result.equals("vaild")){
	      
	    	RequestDispatcher requestDispatcher = request.getRequestDispatcher("ContactServvlet2");
	    	requestDispatcher.forward(request, response);
	    
	    }else {
	    	session.setAttribute("msg", result);
	    	response.sendRedirect("contact.jsp");
	    }
		
		
	}

	
	/*
	 * protected void doPost(HttpServletRequest request, HttpServletResponse
	 * response) throws ServletException, IOException {
	 * 
	 * HttpSession session = request.getSession();
	 * 
	 * String name = request.getParameter("name"); String email =
	 * request.getParameter("email"); String subject =
	 * request.getParameter("subject"); String message =
	 * request.getParameter("message");
	 * 
	 * contactserviceImpl imp = new contactserviceImpl(); String result =
	 * imp.contactService1(name, email, subject, message);
	 * 
	 * session.setAttribute("msg", result); response.sendRedirect("contact.jsp"); }
	 */
}
