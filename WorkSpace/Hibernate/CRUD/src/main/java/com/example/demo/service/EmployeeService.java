package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepo;

import jakarta.persistence.EntityManagerFactory;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class EmployeeService {


	@Autowired
	EntityManagerFactory factory;

	public Employee createNewUser(Employee e) {
		// TODO Auto-generated method stub
		return null;
	}


}
