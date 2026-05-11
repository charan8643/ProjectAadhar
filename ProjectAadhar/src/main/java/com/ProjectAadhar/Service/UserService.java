package com.ProjectAadhar.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;   // ✅ CORRECT
import com.ProjectAadhar.Entity.User;
import com.ProjectAadhar.Exceptions.UserInvalidException;
import com.ProjectAadhar.Exceptions.UserInvalidException.DuplicateException;
import com.ProjectAadhar.Exceptions.UserNotFoundException;
import com.ProjectAadhar.Repository.UserRepository;

@Service

public class UserService {
	
	@Autowired
	private UserRepository repository;
	
	public User createUser(User user) throws  UserNotFoundException {
		
		if (user ==null) {
			throw new UserNotFoundException("User shouldn't be null");
		}
		return repository.save(user);
		
	}
	
	// single user age
	public User getUserAge(User user ) throws UserInvalidException{
		if ( user.getAge() <=0) {
			throw new UserInvalidException("No age ");
		}
		return user;
	}
	

	// multiple user ages
	public List<User> getUserByAge(int age) throws DuplicateException{
		
		List<User> users = repository.findByAge(age);			
		  if (users.size() > 1) {
			throw new DuplicateException("show all duplicates");
		}
		return repository.findByAge(age);
	}
	
	// Gets data and  9	Sorting Age 
	public List <User> getUsersSortedByAge(int age){
		List<User> list =repository.findAll();
		
		list.sort(Comparator.comparingInt(User:: getAge));			
		return list;
	}
	
}
