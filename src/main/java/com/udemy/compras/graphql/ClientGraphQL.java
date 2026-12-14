package com.udemy.compras.graphql;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.udemy.compras.domain.Client;
import com.udemy.compras.domain.ClientService;


@Controller
public class ClientGraphQL{

	public final ClientService clientService;

    ClientGraphQL(ClientService clientService) {
        this.clientService = clientService;
    }

    @QueryMapping
    public Client client(@Argument Long id) {
    	return clientService.findById(id);
    }
    
    @QueryMapping
    public List<Client> clients(){
    	return clientService.findAll();
    }
    
    @MutationMapping
    public Client saveClient(@Argument Long id, @Argument String name, @Argument String email) {
    	return clientService.save(id, name, email);
    }
    
    @MutationMapping
    public Client saveClientObj(@Argument("client") ClientInput input) {
    	return clientService.save(input.getId(), input.getName(), input.getEmail());
    }
    
    @MutationMapping
    public Boolean deleteClient(@Argument Long id) {
    	return clientService.deleteById(id);
    }
    

}
