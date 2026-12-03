package com.form;

import org.apache.struts.action.ActionForm;

// JSP - LoginForm
// You don't need to manually retrieve the values using: request.getParameter("username")
// Struts automatically populates the properties in LoginForm.

public class LoginForm extends ActionForm {
	
	 public LoginForm() {
	    }

	private String username; //must same with property in JSP file
	private String password;
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
