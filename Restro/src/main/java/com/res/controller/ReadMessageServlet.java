package com.res.controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.res.model.ContactPojo;
import com.res.service.contactserviceImp;

@WebServlet("/ReadMessageServlet")
public class ReadMessageServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		
		contactserviceImp contactserviceImp = new contactserviceImp();
		ArrayList<ContactPojo> arrayList = contactserviceImp.readContactServie();
		
		// projo class :dataExit
		// clear : Dao :Exp, Data not Exist
		//null : Service :exp;
		
		if(arrayList==null) {
			session.setAttribute("msg", "somting is rong readdata");
			response.sendRedirect("admin.jsp");
		}else if (arrayList.isEmpty()) {
			session.setAttribute("msg", "somting is rong dao layer");
			response.sendRedirect("admin.jsp");
		}
		else {
			String datetime = arrayList.get(0). getCreated_at();
			if(datetime.equals("ne")) {
				session.setAttribute("msg", "data don't know Exist::");
				response.sendRedirect("admin.jsp");
			}
			else {
				session.setAttribute("contactdata", arrayList);
				response.sendRedirect("ReadContact.jsp");
			}
		}
	}

}
