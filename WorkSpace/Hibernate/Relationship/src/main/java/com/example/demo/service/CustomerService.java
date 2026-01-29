package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;

@Service
public class CustomerService {

	@Autowired
	CustomerRepository customerRepository;

	public List<Customer> allCustomer() {
		// TODO Auto-generated method stub
		return customerRepository.findAll();
	}

	public void deletecustomerById(Integer custId) {
		 customerRepository.deleteById(custId);
		
	}
}
