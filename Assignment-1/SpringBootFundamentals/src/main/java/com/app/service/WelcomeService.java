package com.app.service;

import org.springframework.stereotype.Service;


import com.app.util.Validate;

@Service
public class WelcomeService {
	
	private final Validate validate;
	
	public WelcomeService( Validate validate) {
		this.validate = validate;
	}
	
	public String greet(String name) {

	    validate.isValid(name); // agar invalid → exception throw ho jayega

	    return "Welcome " + name + " to Spring Boot";
	}

}
