package com.example.todo_List.controller;

import java.util.List;

import org.apache.tomcat.util.http.Method;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo_List.entity.Todo;
import com.example.todo_List.entity.User;
import com.example.todo_List.service.TodoService;

@RestController
public class TodoController {
	@Autowired
	TodoService todoService;

	@RequestMapping(method = RequestMethod.POST, value = "/user/{userId}/todo")
	public Todo createTodo(@RequestBody Todo todo , @PathVariable int userId) {
		return todoService.createTodo(todo ,userId);
	}

	@RequestMapping("/user/{userId}/todo")
	public List<Todo> getAllTodos(@PathVariable int userId) {
		return todoService.getAllTodos(userId);
	}

	@RequestMapping(method = RequestMethod.PUT, value = "/user/{userId}/todo/{id}")
	public Todo updateList(@RequestBody Todo todo, @PathVariable long id , @PathVariable int userId) {
		return todoService.updateList(todo, id , userId);
	}

	@RequestMapping(method = RequestMethod.DELETE, value = "/user/{userId}/todo/{id}")
	public void deleteList(@PathVariable Long id , @PathVariable int userId) {
		todoService.deleteList(id ,userId);
	}

}
