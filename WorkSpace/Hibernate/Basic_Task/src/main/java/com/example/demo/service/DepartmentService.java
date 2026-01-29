package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Department;
import com.example.demo.repository.DepartmentRepo;

@Service
public class DepartmentService {

	@Autowired
	DepartmentRepo repo;

	public Department addDepartmentWithEmployee(Department department) {
		
		return repo.saveAndFlush(department);
	}
}
