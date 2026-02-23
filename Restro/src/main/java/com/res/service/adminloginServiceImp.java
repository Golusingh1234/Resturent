package com.res.service;

import com.res.dao.adminloginDaoImp;
import com.res.validation.adminloginValidationimp;

public class adminloginServiceImp implements adminloginService {
    private String result;
	@Override
	public String adminloginService1(String username, String password) {
		
		try {
			adminloginValidationimp adminloginValidationimp = new adminloginValidationimp();
			result= adminloginValidationimp.adminloginValidation(username, password);
			
		} catch (Exception e) {
			e.printStackTrace();
			result="service-error";
		}
		
		return result;
	}
	@Override
	public String adminloginService2(String username, String password) {
		try {
			adminloginDaoImp adminloginDaoImp = new adminloginDaoImp();
			result = adminloginDaoImp.checkAdminLoginData(username, password); 
			
		} catch (Exception e) {
			e.printStackTrace();
			result="service-error";
		}	
		return result;
	}

}
