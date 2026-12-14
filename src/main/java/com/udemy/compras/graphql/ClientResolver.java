package com.udemy.compras.graphql;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import com.udemy.compras.domain.Buy;
import com.udemy.compras.domain.BuyService;
import com.udemy.compras.domain.Client;

@Controller
public class ClientResolver {
	
	private final BuyService buyService;


	ClientResolver(BuyService buyService) {
		this.buyService = buyService;
	}
	
    @SchemaMapping
	public List<Buy> buys(Client c){
		return buyService.findAllByClient(c);
	}
    
    @SchemaMapping
    public List<Buy> buysByQuantity(Client c, @Argument Integer quantity){
		return buyService.findAllByClientAndQuantity(c, quantity);
	}
	
	

}
