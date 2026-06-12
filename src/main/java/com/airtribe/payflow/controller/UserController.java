package com.airtribe.payflow.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.airtribe.payflow.entity.User;
import com.airtribe.payflow.model.UserDto;
import com.airtribe.payflow.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
	
	//Spring boot will create and maintain the lifecycle of the bean, it will create singleton bean on application startup
	@Autowired
	private UserService userService;

	@PostMapping
	public User createUser(@RequestBody @Valid UserDto userDto) {
		User user = new User();
		user.setUpiId(userDto.getUpiId());
		user.setBalance(userDto.getBalance());
		user.setName(userDto.getName());
		user.setPhoneNumber(userDto.getPhoneNumber());
		return userService.registerUser(user);
	}
	
	@GetMapping
	public List<User> getAllUsers(){
		return userService.getAllUsers();
		
	}
	
	@GetMapping("/{userId}")
	public User getuserById(@PathVariable("userId") Long userId){
		return userService.getUserById(userId);
		
	}
	
	@GetMapping("/upi/{upiId}")
	public User getuserByUpiId(@PathVariable("upiId") String upiId){
		return userService.findByUpiId(upiId);
		
	}
	
	
}
