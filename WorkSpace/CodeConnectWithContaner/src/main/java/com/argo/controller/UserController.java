package com.argo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.argo.entity.User;
import com.argo.repository.UserDetailsRepo;


@CrossOrigin("*")
@RestController
@RequestMapping("app/userDetails")
public class UserController {

	@Autowired
	UserDetailsRepo userDetailsRepo;
	
	@GetMapping("/userList")
	public ResponseEntity<List<User>> getDetails() {
		Optional<List<User>> all = Optional.ofNullable(userDetailsRepo.findAll());
		if(all.isPresent()) {
			List<User> list = all.get();
			return ResponseEntity.ok(list);
		}
		else return ResponseEntity.noContent().build();
	}
	
	@PostMapping("/newUser")
	public ResponseEntity<User> persistUser(@RequestBody User user){
		if(user.getUsername()!=null&& !user.getUsername().isEmpty() && user.getPassword()!=null && !user.getPassword().isEmpty()){
			User newuser = userDetailsRepo.save(user);
		return new ResponseEntity<User>(newuser,HttpStatus.CREATED);
		}
		return ResponseEntity.badRequest().build();
	}
}
