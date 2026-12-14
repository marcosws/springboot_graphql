package com.udemy.compras.graphql;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import com.udemy.compras.domain.Product;
import com.udemy.compras.domain.ProductService;

@Controller
public class ProductGraphQL {
	
	private final ProductService productService;

	ProductGraphQL(ProductService productService) {
		this.productService = productService;
	}
	
    @QueryMapping
	public Product product(@Argument Long id) {
		return productService.findById(id);
	}
    
    @QueryMapping
    public List<Product> products(){
    	return productService.findAll();
    }
    
    @MutationMapping
    public Product saveProduct(@Argument("product") ProductInput input) {
    	ModelMapper m = new ModelMapper();
    	Product p = m.map(input, Product.class);
    	return productService.save(p);
    }
    
    @MutationMapping
    public Boolean deleteProduct(@Argument Long id) {
    	return productService.deleteById(id);
    }
    
    @SchemaMapping
    public String priceRealCurrency(Product p) {
        return "R$ " + p.getPrice();
    }
    
}
