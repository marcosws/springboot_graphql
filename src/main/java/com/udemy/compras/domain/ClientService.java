package com.udemy.compras.domain;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class ClientService {
	
	private final ClientRepository clientRepository;


	ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }
	
	public Client findById(Long id) {
		return clientRepository.findById(id).orElse(null);
	}
	
	public List<Client> findAll(){
		return clientRepository.findAll();
	}
	
	@Transactional
	public Client save(Long id, String name, String email) {
    	Client c = new Client();
    	c.setId(id);
    	c.setName(name);
    	c.setEmail(email);
    	return clientRepository.save(c);
	}
	
	@Transactional
	public Boolean deleteById(Long id) {
    	if(clientRepository.findById(id).isPresent()) {
    		clientRepository.deleteById(id);
    		return true;
    	}
    	return false;
    }

}
