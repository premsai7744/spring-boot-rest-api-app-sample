package com.premit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.premit.dto.Student;

@RestController
public class WelcomeController2 {
	

	
	@RequestMapping("/welcome2")
	public String printWelcome2() {
		return "Welcome to premit.";
	}
	
	
	@RequestMapping("/javacourseprice2")
	public double javaCourcePrice2() {
		return 50000.00d;
	}
	
	
	@RequestMapping("/noofseatsavailable2")
	public int printNoOfSeatsAvailabl2() {
		return 50;
	}
	
	
	  @RequestMapping("/getstudent")
	  public Student getStudentInfo() {
		  Student stu = new Student(101,"Ajay");
		  return stu;
	  }
	 
	 
}
