package com.example.todo_List.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.example.todo_List.entity.Todo;
import com.example.todo_List.entity.User;
import com.example.todo_List.repository.AuthRepository;
import com.example.todo_List.repository.TodoRepository;

@Service
public class TodoService {
	@Autowired
	TodoRepository todoRepository;

	@Autowired
	AuthRepository userRepository;

	public Todo createTodo(Todo todo, int userId) {
		if (todo == null) {
			throw new IllegalArgumentException("Todo is empty");
		}
		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
		todo.setUser(user);
		todo.setCreatedAt(LocalDateTime.now());
		todo.setUpdatedAt(todo.getCreatedAt());
		return todoRepository.save(todo);
	}

	public List<Todo> getAllTodos(int userId) {
		return todoRepository.findByUserId(userId);
	}

	public Todo updateList(Todo todo, long id, int userId) {
		Todo todo1 = todoRepository.findById(id).orElse(null);
		if (todo1.getUser().getId() != userId) {
			throw new RuntimeException("User is not allowed to update");
		}
		todo1.setTitle(todo.getTitle());
		todo1.setDescription(todo.getDescription());
		todo1.setCompleted(todo.isCompleted());
		todo1.setUpdatedAt(LocalDateTime.now());
		return todoRepository.save(todo1);

	}

	public void deleteList(Long id , int userId) {
		Todo todo = todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));
		if (todo.getUser().getId() != userId) {
			throw new RuntimeException("User is not allowed to delete");
		}
		todoRepository.delete(todo);

	}

}
