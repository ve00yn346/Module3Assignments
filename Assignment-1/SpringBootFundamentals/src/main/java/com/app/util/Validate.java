package com.app.util;

import org.springframework.stereotype.Component;

import com.app.exception.InvalidNameException;

@Component
public class Validate {
	
	private final Formater formater;
	
	public Validate(Formater formater) {
		this.formater=formater;
	}
	
	
	  public boolean isValid(String name) {

	        if (formater.isCheckNameSpell(name)) {
	            return true;
	        }

	        throw new InvalidNameException("Insert the valid name");
	    }
	
	
	
	

}
