package com.udemy.compras.graphql;

import java.util.Date;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import com.udemy.compras.domain.Buy;
import com.udemy.compras.domain.BuyService;
import com.udemy.compras.domain.ClientService;
import com.udemy.compras.domain.ProductService;
import com.udemy.compras.graphql.dto.BuyResume;

@Controller
public class BuyGraphQL {
	
	private final BuyService buyService;
	private final ClientService clientService;
	private final ProductService productService;

	BuyGraphQL(ProductService productService, ClientService clientService, BuyService buyService) {
		this.productService = productService;
		this.clientService = clientService;
		this.buyService = buyService;
	}
	
    @QueryMapping
	public Buy buy(@Argument Long id) {
		return buyService.findById(id);
	}
    
    @QueryMapping
    public List<Buy> buys(@Argument int page, @Argument int size){
    	return buyService.findAll(PageRequest.of(page, size, Sort.by("quantity").descending())).getContent();
    }
    
    @QueryMapping
    public List<BuyResume> buysReport(){
    	return buyService.findAllBuysReport();
    }
    
    @MutationMapping
    public Buy saveBuy(@Argument("buy") BuyInput input) {
    	
    	ModelMapper m = new ModelMapper();
    	Buy b = m.map(input, Buy.class);
    	
    	b.setDate(new Date());
    	b.setClient(clientService.findById(input.getClientId()));
    	b.setProduct(productService.findById(input.getProductId()));
    	
    	return buyService.save(b);
    	
    }
    
    @MutationMapping
    public Boolean deleteBuy(@Argument Long id) {
    	return buyService.deleteById(id);
    }
    
    @SchemaMapping
    public String status(Buy b) {
        return "Teste : " + b.getStatus();
    }
	
	

}
