package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Product;

import jakarta.validation.Valid;

@Service
public interface ProductService {

	Product addProduct(@Valid Product product);
	
	 
	
	

}
