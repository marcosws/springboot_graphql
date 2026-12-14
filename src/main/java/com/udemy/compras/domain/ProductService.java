package com.udemy.compras.domain;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class ProductService {
	
	private final ProductRepository productRepository;

	ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
	public List<Product> findAll(){
		return productRepository.findAll();
	}
	
	public Product findById(Long id) {
		return productRepository.findById(id).orElse(null);
	}
	
	@Transactional
	public Product save(Product p) {
		return productRepository.save(p);
	}
	
	@Transactional
	public Boolean deleteById(Long id) {
		if(productRepository.findById(id).isPresent()) {
			productRepository.deleteById(id);
			return true;
		}
		return false;
	}
	

}
