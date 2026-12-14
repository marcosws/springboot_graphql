package com.udemy.compras.graphql;

import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import com.udemy.compras.domain.Buy;
import com.udemy.compras.domain.Client;
import com.udemy.compras.domain.ClientService;
import com.udemy.compras.domain.Product;
import com.udemy.compras.domain.ProductService;

@Controller
public class BuyResolver {
	
	private final ClientService clientService;
	
	private final ProductService productService;


	BuyResolver(ClientService clientService, ProductService productService) {
		this.clientService = clientService;
		this.productService = productService;
	}
	
    @SchemaMapping
	public Client client(Buy b) {
		return clientService.findById(b.getClient().getId());
	}
	
    @SchemaMapping
	public Product product(Buy b) {
		return productService.findById(b.getProduct().getId());
	}

}
