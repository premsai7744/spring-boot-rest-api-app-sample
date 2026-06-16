package com.premit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WelcomeController {
	
	@ResponseBody
	@RequestMapping("/welcome")
	public String printWelcome() {
		return "Welcome to premit.";
	}
	
	@ResponseBody
	@RequestMapping("/javacourseprice")
	public double javaCourcePrice() {
		return 50000.00d;
	}
	
	@ResponseBody
	@RequestMapping("/noofseatsavailable")
	public int printNoOfSeatsAvailable() {
		return 50;
	}
	
	
}
