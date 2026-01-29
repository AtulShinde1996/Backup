package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.ClientController;
import com.example.demo.entity.Client;
import com.example.demo.repository.ClientRepo;

@Service
public class ClientService {

    

	@Autowired
	ClientRepo repo;

   

	public Client createClient(Client client) {
		
		return null;
	}

	public List<Client> createClient(List<Client> client) {
		if(client.size()==0) {
			 throw new RuntimeException("no one client is Found");
		}
		List<Client> clientAdd=new ArrayList<>();
	//	client.forEach(c->{
		for(Client c:client) {
			System.out.println("client Name:-"+c.getClientName()+" --- "+"Email ->"+c.getEmail());
			repo.save(c);
			clientAdd.add(c);
		}
		//});
		return clientAdd;
		//return saveAll(client);
	}
}
