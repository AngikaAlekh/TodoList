package com.example.todo_List.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.example.todo_List.entity.Todo;


public interface TodoRepository extends CrudRepository<Todo , Long>{

	List<Todo> findByUserId(int userId);

}
