package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.dto.AddUserRequest;
import com.example.demo.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MainController {
	private  final UserService userService;
	@GetMapping({"/", "/home"})
	public String getMappingHome() {
		return "home";
	}
	@GetMapping("/login")
	public String getMappingLogin() {
		return "login";
	}
	@PostMapping("/login")
	public String postMappingLogin() {
		
		return "redirect:/home";
	}
	@GetMapping("/signup")
	public String getMappingSignUp() {
		return "signup";
	}
	@PostMapping("/signup")
	public String postMappingSignUp(@ModelAttribute AddUserRequest request) {
		userService.save(request);
		return "redirect:/home";
	}
}
