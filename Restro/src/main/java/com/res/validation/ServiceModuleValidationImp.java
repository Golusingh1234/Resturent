package com.res.validation;

public class ServiceModuleValidationImp implements ServiceModuleValidation {
     private String result;
	@Override
	public String servicemoduleValidation(String iconname, String title, String description) {
		   // Null safety
        if (iconname == null || title == null || description == null) {
            return "Fields must not be null";
        }

        int iconname_len = iconname.length();
        int title_len = title.length();
        int description_len = description.length();

        // Invalid icon name length
        if (iconname_len < 4 || iconname_len > 30) {
            return "Invalid icon name";
        }

        // Invalid title length
        if (title_len < 4 || title_len > 18) {
            return "Invalid title";
        }

        // Invalid description length
        if (description_len < 40 || description_len > 70) {
            return "Invalid description";
        }

        return "valid";
	}

}
