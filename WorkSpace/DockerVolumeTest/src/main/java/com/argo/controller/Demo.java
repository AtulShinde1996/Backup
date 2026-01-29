package com.argo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.argo.entity.Employee;
import com.argo.repository.EmployeeRepository;

@RestController
public class Demo {
	
	@Autowired
	EmployeeRepository emRepo;
	
	@GetMapping("/test")
	public List<Employee> getDemo() {
		return emRepo.findAll();
	}

}
