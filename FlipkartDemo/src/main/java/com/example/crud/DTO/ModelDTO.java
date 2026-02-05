package com.example.crud.DTO;

import jakarta.validation.constraints.NotBlank;

public class ModelDTO {
	@NotBlank(message="Product name is required")
	private String name;
	@NotBlank(message="Product description is required")
	private String description;
	private Double price;
	private Integer quantity;
	public ModelDTO() {}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	
	

}
