  package com.res.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class adminloginDaoImp implements adminloginDao {
    private String result;
	@Override
	public String checkAdminLoginData(String username, String password) {
		try {
            Connection connection = Connectionfactroy.getConnection();

           // System.out.println("Connected User = " + connection.getMetaData().getUserName());
            String sql="select * from adminlogin where username=? and password=? ";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next()) {
            	String user = rs.getString(1);
            	String pwd = rs.getString(2);
            	System.out.println(user);
            	
            	return result="Exist";
            }else {
            	return result="NotExist";
            }
            
		} catch (Exception e) {
			result="DaoError";
			e.printStackTrace();
		}
		
		return result;
	}

}
