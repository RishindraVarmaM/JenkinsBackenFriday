package com.klef.jenkins.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/jenkinsapi")
public class ClientController {
	@GetMapping("/")
	public String Home() {
		return "Home" ;
	}

	@GetMapping("/Login")
    public String Login() {
		return "Login" ;
	}

	@GetMapping("/Demo")
	public String Demo() {
		return "Demo" ;
	}

	@GetMapping("/Admin")
	public String Admin() {
		return "Admin" ;
	}


}