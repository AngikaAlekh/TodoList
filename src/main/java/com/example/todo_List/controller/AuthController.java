package com.example.todo_List.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo_List.entity.User;
import com.example.todo_List.service.AuthService;

@RestController
@RequestMapping("/api/auth") 
public class AuthController {
	@Autowired
	AuthService authService;

	@RequestMapping(method = RequestMethod.POST, value = "/register")
	public User registerd(@RequestBody User user) {
		return authService.registerd(user);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/login")
	public String login(@RequestBody User user) {
		return authService.login(user.getUserName(),user.getPassword());

	}

}
