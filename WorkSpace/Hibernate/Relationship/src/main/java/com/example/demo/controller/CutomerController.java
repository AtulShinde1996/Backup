package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Customer;
import com.example.demo.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CutomerController {

	@Autowired
	CustomerService customerService;
	
	@GetMapping("/details")
	public ResponseEntity<List<Customer>>allCustomerDetails(){
		List<Customer>customerDetails=customerService.allCustomer();
		if(customerDetails.size()==0) {
			throw new RuntimeException("no one user is found..");
		}
		return new ResponseEntity<List<Customer>>(customerDetails,HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteCustomer/{id}")
	public ResponseEntity<String> deleteCustomer(@PathVariable Integer custId){
		customerService.deletecustomerById(custId);
		return new ResponseEntity<String>("customer delete sucessfully..",HttpStatus.NO_CONTENT);
	}
}
