package com.ProjectAadhar.Controller;

import org.springframework.web.bind.annotation.PostMapping;


import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ProjectAadhar.Entity.User;
import com.ProjectAadhar.Exceptions.UserNotFoundException;
import com.ProjectAadhar.Service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
	private UserService userService;
	

	@PostMapping("/create")
	
	public User createUser(@RequestBody User user) throws UserNotFoundException {
		
		
		return userService.createUser(user);
		
	}
	
	@GetMapping("age")
	
	public User getUserAge (User user) {
		return userService.getUserAge(user);
	}
	
	@GetMapping("/all")
	
	public List<User> getUserByAge(int age) {
		
		return userService.getUserByAge(age);
	}
	
	@GetMapping("/Sorts")
	
	public List<User> getSortedAge(User user){
		return userService.getUsersSortedByAge(0);
	}
}
