package com.udemy.compras.domain;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.udemy.compras.domain.exception.BusinessException;
import com.udemy.compras.graphql.dto.BuyResume;

import jakarta.transaction.Transactional;

@Service
public class BuyService {
	
	private final BuyRepository buyRepository;

	BuyService(BuyRepository buyRepository) {
		this.buyRepository = buyRepository;
	}

	public List<Buy> findAll(){
		return buyRepository.findAll();
	}
	
	public Buy findById(Long id) {
		return buyRepository.findById(id).orElse(null);
	}
	
	@Transactional
	public Buy save(Buy b) {
		
		if(b.getQuantity() > 100) {
			throw new BusinessException("Não é possivel fazer uma compra com mais de 100 itens");
		}
		return buyRepository.save(b);
		
	}
	
	@Transactional
	public Boolean deleteById(Long id) {
		if(buyRepository.findById(id).isPresent()) {
			buyRepository.deleteById(id);
			return true;
		}
		return false;
	}

	public List<Buy> findAllByClient(Client c) {
		return buyRepository.findAllByClient(c);
	}
	
	public List<Buy> findAllByClientAndQuantity(Client c, Integer quantity) {
		return buyRepository.findAllByClientAndQuantity(c, quantity);
	}

	public List<BuyResume> findAllBuysReport() {
		return buyRepository.findAllBuysReport();
	}

	public Page<Buy> findAll(Pageable page) {
		return buyRepository.findAll(page);
	}

}
