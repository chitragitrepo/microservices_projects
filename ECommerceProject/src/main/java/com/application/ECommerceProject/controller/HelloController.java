package com.application.ECommerceProject.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	
	@GetMapping("/home")
	public String greet() {
		return "Hello Welcome to E-Commerce application";
	}

}
