package com.res.controller;

/*
 * if (arrayList == null) { session.setAttribute("msg",
 * "somting is rong readdata"); response.sendRedirect("service.jsp"); } else if
 * (arrayList.isEmpty()) { session.setAttribute("msg",
 * "somting is rong dao layer"); response.sendRedirect("service.jsp"); } else {
 * String datetime = arrayList.get(0).getCreated_at(); if
 * (datetime.equals("ne")) { session.setAttribute("msg",
 * "data don't know Exist::"); response.sendRedirect("service.jsp"); } else {
 * session.setAttribute("serviceList", arrayList);
 * response.sendRedirect("service.jsp"); } }
 */

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.res.model.ServiceModulePojo;
import com.res.service.ServiceModuleServiceImp;

@WebServlet("/ReadServiceModule")
public class ReadServiceModule extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();

		ServiceModuleServiceImp serviceModuleServiceImp = new ServiceModuleServiceImp();
		ArrayList<ServiceModulePojo> arrayList = serviceModuleServiceImp.readService();
		session.setAttribute("check", "from servlet");
		
		if (arrayList == null || arrayList.isEmpty()) {
		    session.setAttribute("msg", "No service data found");
		} else {
		    session.setAttribute("serviceList", arrayList);
		}

	}

}
