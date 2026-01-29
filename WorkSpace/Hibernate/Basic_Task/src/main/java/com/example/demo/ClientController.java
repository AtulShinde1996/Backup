package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Client;
import com.example.demo.service.ClientService;

@RestController
@RequestMapping("/client")
public class ClientController {
	private  final ClientService service;
	

	public ClientController(ClientService service) {
		super();
		this.service = service;
	}


	@PostMapping("/add")
	public ResponseEntity<List<Client>> addNewClient(@RequestBody List<Client> client){
	List<Client> newClient=service.createClient(client);
		return new ResponseEntity<List<Client>>(newClient,HttpStatus.CREATED);
	}
}
