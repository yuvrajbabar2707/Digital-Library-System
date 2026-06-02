package com.adhiandjava.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Product {


	@Id
	private Integer productId;
	private String productName;
	private String brand;
	private Double price;
	private Integer quantity;
	private String category;
	
}
