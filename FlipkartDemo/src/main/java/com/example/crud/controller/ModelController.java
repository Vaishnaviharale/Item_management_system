package com.example.crud.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.DTO.ModelDTO;
import com.example.crud.entity.Model;
import com.example.crud.service.ModelService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ModelController {
private  ModelService modelService;

public ModelController(ModelService modelService) {
	super();
	this.modelService = modelService;
}
// Add New Product
@PostMapping("/add")
public ResponseEntity<Model> addProduct(@Valid @RequestBody ModelDTO model){
	Model item=modelService.addProduct(model);
	return ResponseEntity.ok(item);	
}
//Get Product by ID
@GetMapping("/getById/{id}")
public ResponseEntity<?> getItemById(@PathVariable Long id){
	return modelService.getProductById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	
}

}
