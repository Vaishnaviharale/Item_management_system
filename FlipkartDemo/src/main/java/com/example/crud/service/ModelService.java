package com.example.crud.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.crud.DTO.ModelDTO;
import com.example.crud.entity.Model;

@Service
public class ModelService {
	private final List<Model> items=new ArrayList<>();
	private long idCount=1;
//Add new Product
	public Model addProduct(ModelDTO model1) {
		Model model=new Model();
		model.setId(idCount++);
		model.setName(model1.getName());
		model.setDescription(model1.getDescription());
		model.setPrice(model1.getPrice());
		model.setQuantity(model1.getQuantity());
		items.add(model);
		return model;	
	}
//Get Product By Id
public Optional<Model>getProductById(long id){
	return items.stream().filter(item -> item.getId().equals(id)).findFirst();
}
	

}
