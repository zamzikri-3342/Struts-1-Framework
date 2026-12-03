package com.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.form.LoginForm;



public class LoginAction extends Action {
	
	/*
	 * 1. must have execute method 
	 * 2. receive Form value 
	 * 3. do logic 
	 * 4. forward use findForward() - will read by struts-config
	 */
	
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest req, HttpServletResponse res) {
		LoginForm loginForm = (LoginForm) form; //cast because form is parent type
		
		// get value form Form
		String username = loginForm.getUsername();
		String password = loginForm.getPassword();
		
		//logic
		if("admin".equals(username) && "1234".equals(password)) {
			return mapping.findForward("success");
		}else {
			return mapping.findForward("failure");
		}
		
	}
}

