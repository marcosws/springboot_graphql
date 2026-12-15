package com.udemy.compras.domain;

import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class ClientService {
	
	private final ClientRepository clientRepository;


	ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }
	
	@Cacheable(value = "clients", key = "#id", unless = "#result == null")
	public Client findById(Long id) {
		return clientRepository.findById(id).orElse(null);
	}
	
	@Cacheable(value = "clientsAll")
	public List<Client> findAll(){
		return clientRepository.findAll();
	}
	
	@Transactional
	@Caching(evict = {
		    @CacheEvict(value = "clients", key = "#result.id", condition = "#result != null"),
		    @CacheEvict(value = "clientsAll", allEntries = true)
		})
	public Client save(Long id, String name, String email) {
    	Client c = new Client();
    	c.setId(id);
    	c.setName(name);
    	c.setEmail(email);
    	return clientRepository.save(c);
	}
	
	@Transactional
	@Caching(evict = {
		    @CacheEvict(value = "clients", key = "#id"),
		    @CacheEvict(value = "clientsAll", allEntries = true)
		})
	public Boolean deleteById(Long id) {
    	if(clientRepository.findById(id).isPresent()) {
    		clientRepository.deleteById(id);
    		return true;
    	}
    	return false;
    }

}
