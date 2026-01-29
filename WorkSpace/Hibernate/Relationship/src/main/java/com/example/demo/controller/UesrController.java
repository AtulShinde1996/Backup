package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin
@RequestMapping("/user")
public class UesrController {

	@Autowired
	UserService userService;
	
	@PostMapping("/newuser")
	public ResponseEntity<User>newUserCreation(@Valid @RequestBody User user){
		User newUserDetail=userService.newUser(user);
		return new ResponseEntity<User>(newUserDetail,HttpStatus.CREATED);
	}
	
	@PostMapping("/search")
	public ResponseEntity<List<User>>search(@RequestParam(required = false) String userName,
			@RequestParam(required = false)int proId){
		List<User> obj=userService.search(userName,proId);
		return new ResponseEntity<List<User>>(obj,HttpStatus.OK);
	}
	
}
