package com.res.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.res.model.ContactPojo;
import com.res.model.ServiceModulePojo;

public class ServiceDaoImp implements ServiceDao {

	@Override
	public String saveService(String iconname, String title, String description, String created_at) {
		String result = "";

        try {
            Connection connection = Connectionfactroy.getConnection();

            System.out.println("Connected User = " + connection.getMetaData().getUserName());

            /*String sql = "INSERT INTO Service ( iconname, title, description, created_at) "
                    + "VALUES (?, ?, ?, CURRENT_TIMESTAMP)";*/
            String sql = "INSERT INTO service_module(iconname, title, description) VALUES (?,?,?)";
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, iconname);
            stmt.setString(2, title);
            stmt.setString(3, description);
            //stmt.setString(4, created_at);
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
	public ArrayList<ServiceModulePojo> readAllService() {
		ArrayList<ServiceModulePojo> arrayList = new ArrayList<ServiceModulePojo>();
		
		try {
	            Connection connection = Connectionfactroy.getConnection();
                String sql="select * from service_module";
                
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery();
                if(!rs.next()) {
                	arrayList.add(new ServiceModulePojo(0, "ne", "ne", "ne", "ne"));
                }
                else {
                	do {
                		ServiceModulePojo serviceModulePojo = new ServiceModulePojo(rs.getInt("id"), rs.getString("iconname"),
                            	rs.getString("title"),rs.getString("description"), rs.getString("created_at"));
                            	arrayList.add(serviceModulePojo);
                	}
                	while(rs.next());
                }
	            //System.out.println(arrayList.size());

	        } catch (Exception e) {
	           
	            e.printStackTrace();
	            arrayList.clear();
	        }
		return arrayList;
	}

	@Override
	public ArrayList<ServiceModulePojo> readFourService() {
ArrayList<ServiceModulePojo> arrayList = new ArrayList<ServiceModulePojo>();
		
		try {
	            Connection connection = Connectionfactroy.getConnection();
                String sql="select * from service_module LIMIT 4";
                
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery();
                if(!rs.next()) {
                	arrayList.add(new ServiceModulePojo(0, "ne", "ne", "ne", "ne"));
                }
                else {
                	do {
                		ServiceModulePojo serviceModulePojo = new ServiceModulePojo(rs.getInt("id"), rs.getString("iconname"),
                            	rs.getString("title"),rs.getString("description"), rs.getString("created_at"));
                            	arrayList.add(serviceModulePojo);
                	}
                	while(rs.next());
                }
	            //System.out.println(arrayList.size());

	        } catch (Exception e) {
	           
	            e.printStackTrace();
	            arrayList.clear();
	        }
		return arrayList;
	}

	@Override
	public String deleteSerive(int id) {
		   String result;
			try {
	            Connection connection = Connectionfactroy.getConnection();
	            System.out.println("Connected User = " + connection.getMetaData().getUserName());
	            
	         String sql= "DELETE FROM service_module WHERE id= ?";

	            PreparedStatement stmt = connection.prepareStatement(sql);
	            
	            stmt.setInt(1, id);
	            //System.out.println("Executing Insert...");
	            
	            int rows = stmt.executeUpdate();
	           // System.out.println("Rows inserted = " + rows);
	            
	            if (rows==1) {
	                result = "Serivec Delete is delete successfully!";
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
