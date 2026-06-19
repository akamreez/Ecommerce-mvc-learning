package com.example.Ecommerce.service;
import com.example.Ecommerce.repository.*;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Ecommerce.entity.*;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository pr;
	
	public void CreateProduct(Product product) {
		
		//You receive the product object from user via controller
		
		pr.save(product);
		/*
		save() can do BOTH

		New object (no existing id)
		    -> INSERT

		Existing object (existing id)
		    -> UPDATE
		*/
	}
	
	public List<Product> getAllProducts(){
		
		return pr.findAll();
	}
	
	public Product getProductbyId(int id) {
		//You can also use return type as Optional<Product> , for this .orElse(null) is not required.
		return pr.findById(id).orElse(null);
	}
	
	public void deleteProductbyId(int id) {
		
		pr.deleteById(id);
	}
	
	public void deleteAllProducts() {
		
		pr.deleteAll();
	}
	
	public void updateProduct(Product product) {
		pr.save(product);
		// the update is done by the user via postman in rest api , in MVC its via html by the user
	}
	
	
}
