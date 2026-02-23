package com.res.dao;

import java.util.ArrayList;

import com.res.model.ContactPojo;

public interface Contactdao {
    public String saveContact(String name, String email, String subject, String message,String datetime);
    public ArrayList<ContactPojo> readContact();
    public String deleteContact(int customer_id);
    
}
