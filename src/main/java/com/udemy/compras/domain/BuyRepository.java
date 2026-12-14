package com.udemy.compras.domain;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.udemy.compras.graphql.dto.BuyResume;

public interface BuyRepository extends JpaRepository<Buy, Long>{

	@Query("select b from Buy b where b.client = :client")
	List<Buy> findAllByClient(@Param("client") Client c);
	
	List<Buy> findAllByClientAndQuantity(Client c, Integer quantity);

	@Query("select new com.udemy.compras.graphql.dto.BuyResume(b.id, cli.name, p.name, b.quantity) from Buy b inner join b.client cli inner join b.product p")
	List<BuyResume> findAllBuysReport();

}
