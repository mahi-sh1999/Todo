package com.example.webapp;

import org.springframework.stereotype.Service;

@Service
public class AtuthenticaitonService {
	
	public boolean authenticate(String username,String password) {
		
	boolean isValidUserName = username.equalsIgnoreCase("in28minutes");
	boolean isValidPassword = password.equalsIgnoreCase("dummy");
	
	return isValidUserName && isValidPassword;

	
	}

}
