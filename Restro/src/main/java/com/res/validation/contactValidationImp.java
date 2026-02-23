package com.res.validation;

public class contactValidationImp implements contactValidation {
    private String result;
	@Override
	public String contactValidatn(String name, String email, String subject, String message) {
		
		int name_len    = name.length();
		int email_len   = email.length();
		int subject_len = subject.length();
		int message_len = message.length();
		
		if (name_len > 50 && name_len < 5) {
			result="Invalid name";
		}
		else if (email_len < 10 && email.contains("@")) {
			result="invalid email";
		}
		else if (subject_len < 4 && subject_len > 70) {
			result="invalid subject";
		}
		else if(message_len < 6 && message_len > 500) {
			result="invalid message";
		}
		else {
			result="valid";
		}
		
		return result;
	}

}
