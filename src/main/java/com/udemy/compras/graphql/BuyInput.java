package com.udemy.compras.graphql;

import lombok.Data;

@Data
public class BuyInput {
	
	private Long id;
	private Integer quantity;
	private String status;
	private Long clientId;
	private Long productId;

}
