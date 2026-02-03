package com.app.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.ApplicationHealthDto;
import com.app.service.WelcomeService;


@RestController
@RequestMapping("/api")
public class WelcomeController {
	
	private final WelcomeService welcomeService;
	
	@Value("${app.author}")
	private String appAuthorName;
	
	
	
	public WelcomeController(WelcomeService welcomeService) {
		this.welcomeService=welcomeService;
	}
	
	
	@GetMapping("/appauthorname")
	public String getAppAuthorName() {
		return appAuthorName;
	}
	

	
	@GetMapping("welcome/{name}")
	public String welcome(@PathVariable String name) {
		
		return welcomeService.greet(name);
		
		
		
		
	}
	
	
	@GetMapping("/health")
	public ResponseEntity<ApplicationHealthDto> getHealth(){
		
		ApplicationHealthDto response = ApplicationHealthDto.builder()
	            .health("UP")
	            .application("welcome-app")
	            .build();
		
		return ResponseEntity.ok(response);
	}
	
	
	
	
	

}
