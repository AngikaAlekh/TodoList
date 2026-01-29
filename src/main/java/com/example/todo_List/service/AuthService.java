package com.example.todo_List.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.todo_List.entity.User;
import com.example.todo_List.repository.AuthRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class AuthService {
	@Autowired
	AuthRepository authRepository;
	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	//private PasswordEncoder passwordEncoder;

	public User registerd(User user) {
		if (user == null) {
			throw new RuntimeException("User cannot be null");
		}
		String password = user.getPassword();
		user.setPassword(passwordEncoder.encode(password)); // password ko hide ke liye
		return authRepository.save(user);
	}

	public String login(String userName, String password) {
		User user = authRepository.findByUserName(userName).orElseThrow(() -> new RuntimeException("User not found"));
		if (isPasswordMatching(password,user.getPassword())) {
			return "login successful";
		} else {
			throw new RuntimeException("Password Incorrect");
		}

	}

	private boolean isPasswordMatching(String currentPassword, String userPassword) {
		return passwordEncoder.matches(currentPassword, userPassword);
	}

}
