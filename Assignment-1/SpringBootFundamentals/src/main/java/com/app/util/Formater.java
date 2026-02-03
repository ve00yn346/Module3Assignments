package com.app.util;

import org.springframework.stereotype.Component;

@Component
public class Formater {
	
	public boolean isCheckNameSpell(String name) {
		
		if (name == null || name.isBlank()) {
            return false;
        }

       
        return name.matches("[A-Za-z ]+");
		
	}

}
