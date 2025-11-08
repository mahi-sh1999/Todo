package com.example.webapp;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes("name")
public class WelcomeController {
//	private AtuthenticaitonService authenticationService = new AtuthenticaitonService();

	
	public WelcomeController() {
		super();
	}
private String getLoggedInUserName() {
	Authentication authenticaiton= SecurityContextHolder.getContext().getAuthentication();
	return authenticaiton.getName();
}



//	public loginController(AtuthenticaitonService authenticationService) {
//	
//		this.authenticationService = authenticationService ;
//	}



	
	//http://localhost:8080/login
	//http://localhost:8080/login?name=maheh
	/* @RequestMapping("/login")
	public String goToLoginPage( @RequestParam String name,ModelMap model) {
		model.put("name", name);
		System.out.println("Request paramis "+name);
		return "login";
	}
	*/
	
	
	@RequestMapping(value = "/",method = RequestMethod.GET)

	public String goToWelcomePage(ModelMap model ) {
		model.put("name", getLoggedInUserName() );

		return "welcome";
	}
	
	

//	@RequestMapping(value = "/login",method = RequestMethod.POST)
//
//	public String goToWelcomePage(@RequestParam String name,@RequestParam String password,ModelMap model) {
//	
//		
//		//authenticaiton.
//	//name =in28minutes
//		//pass=dummy
//		
//		if(authenticationService.authenticate(name, password)) {
//			model.put("name", name);
//			model.put("password", password);
//			
//			
//			
//		return "welcome";
//		}
//		model.put("errorMessage", "incorrect credentials");
//		return "login";
//	}
//	
//	
	
	
}
