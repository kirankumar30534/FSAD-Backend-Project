package com.SPA.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.SPA.service.AdminService;

@Controller
@CrossOrigin("*")
public class AdminController 
{
	@Autowired
	private AdminService adminService;
	
	
	@GetMapping("/")
	public String index()
	{
		return "Full Stack SDP 29 Project";
	}
	
	@PostMapping("/login/{u}/{p}")
	public String verifyAdminusernameandPassword()
	{
		return "";
		
	}

}
