package com.res.validation;

public class adminloginValidationimp implements AdminloginValidation {
    private String result;
	@Override
	public String adminloginValidation(String username, String password) {
		
		try {
			int user_len= username.length();
			int pass_len= password.length();
			
			if (user_len<6 ||user_len>16) {
				result = "invalid username";
			} else if (pass_len<6 || pass_len>16) 
			{
			   result ="invalid password";	
			}
			else {
               result="valid";
			}
			
		} catch (Exception e) {
		  result="someting is worng validtionadmin";
		  e.printStackTrace();
		}
		
		
		return result;
	}

}
