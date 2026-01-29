package com.example.todo_List.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.todo_List.service.TodoService;

import org.springframework.ui.Model;

@Controller
public class ViewPageController {
	@Autowired
	private TodoService todoService;

	@GetMapping("/login")
	public String loginPage() {
		return "login-page";
	}

	@GetMapping("/register")
	public String registerPage() {
		return "register-page";
	}

	@GetMapping("/user/{userId}/todo-page")
	public String todoPage(@PathVariable int userId, Model model) {

		model.addAttribute("userId", userId);
		model.addAttribute("todos", todoService.getAllTodos(userId));

		return "todo-list";
	}

}
