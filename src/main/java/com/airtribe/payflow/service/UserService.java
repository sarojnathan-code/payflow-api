package com.airtribe.payflow.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.airtribe.payflow.entity.User;
import com.airtribe.payflow.exception.UserNotFoundException;
import com.airtribe.payflow.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public User registerUser(User user) {
		return userRepository.save(user);
	}
	
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}
	
	public User getUserById(Long userId) {
		Optional<User> user =  userRepository.findById(userId);
		if(user.isEmpty()) {
			throw new UserNotFoundException();
		}
		 return user.get();
	}
	
	public User findByUpiId(String upiId) {
		Optional<User> user =  Optional.ofNullable(userRepository.findUserByUpiId(upiId));
		if(user.isEmpty()) {
			throw new UserNotFoundException();
		}
		 return user.get();
	}

}
