package com.udemy.compras.graphql.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BuyResume {
	private Long buyId;
	private String client;
	private String product;
	private int quantity;
}
