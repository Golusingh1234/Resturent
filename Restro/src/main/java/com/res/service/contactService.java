package com.res.service;

import java.util.ArrayList;

import com.res.model.ContactPojo;

public interface contactService {
    
	public String contactService1(String name, String email, String subject, String message);
	public String contactService2(String name, String email, String subject, String message);
	public String deleteService(String customer_id);
	
	public ArrayList<ContactPojo> readContactServie();
	
}
