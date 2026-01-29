package com.example.todo_List.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.example.todo_List.entity.User;

public interface AuthRepository extends CrudRepository<User, Integer> {
	public Optional<User> findByUserName(String userName);
}
