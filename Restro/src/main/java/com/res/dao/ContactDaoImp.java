
package com.res.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.res.model.ContactPojo;

public class ContactDaoImp implements Contactdao {

    @Override
    public String saveContact(String name, String email, String subject, String message, String created_at) {
        String result = "";

        try {
            Connection connection = Connectionfactroy.getConnection();

            System.out.println("Connected User = " + connection.getMetaData().getUserName());

            String sql = "INSERT INTO Customer (name, email, subject, message, created_at) "
                    + "VALUES (?, ?, ?, ?, CURRENT_TIMESTAMP)";
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, subject);
            stmt.setString(4, message);
            //stmt.setString(5, created_at);

            System.out.println("Executing Insert...");
            int rows = stmt.executeUpdate();
            System.out.println("Rows inserted = " + rows);

            if (rows > 0) {
                result = "Message inserted successfully!";
            } else {
                result = "Insert failed.";
            }
        } catch (Exception e) {
            result = "SQL Error: " + e.getMessage();
            e.printStackTrace();
        }

        return result;
    }

	@Override
	public ArrayList<ContactPojo> readContact() {
		ArrayList<ContactPojo> arrayList = new ArrayList<ContactPojo>();
		
		try {
	            Connection connection = Connectionfactroy.getConnection();
                String sql="select * from Customer";
                
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery();
               if(!rs.next()) {
            	   arrayList.add(new ContactPojo(0, "ne", "ne", "ne", "ne", "ne"));
               }else {
                  
            	   do {
            			arrayList.add(new  ContactPojo(rs.getInt("customer_id"), rs.getString("name"), rs.getString("email"), 
                       			rs.getString("subject"), rs.getString("message"),rs.getString("created_at")));
            	   }
            	   
            	   while(rs.next());
             }
	          System.out.println(arrayList.size());

	        } catch (Exception e) {
	           
	            e.printStackTrace();
	            arrayList.clear();
	        }
		return arrayList;
	}

	@Override
	public String deleteContact(int customer_id) {
	   String result;
		try {
            Connection connection = Connectionfactroy.getConnection();
            System.out.println("Connected User = " + connection.getMetaData().getUserName());
            
         String sql= "DELETE FROM Customer WHERE customer_id = ?";

            PreparedStatement stmt = connection.prepareStatement(sql);
            
            stmt.setInt(1, customer_id);
            //System.out.println("Executing Insert...");
            
            int rows = stmt.executeUpdate();
           // System.out.println("Rows inserted = " + rows);
            
            if (rows==1) {
                result = "Message is delete successfully!";
            } else {
                result = "Insert failed.";
            }
        } catch (Exception e) {
            result = "SQL Error: " + e.getMessage();
            e.printStackTrace();
        }
        return result;
	}
}
