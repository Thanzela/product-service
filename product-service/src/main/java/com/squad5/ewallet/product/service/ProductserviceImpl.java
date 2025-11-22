package com.squad5.ewallet.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.squad5.ewallet.product.entity.Products;
import com.squad5.ewallet.product.repository.ProductRepository;


@Service
public class ProductserviceImpl {
	
	@Autowired
	ProductRepository productRepository;
	
	 public Products createProduct(Products product) {
	        return productRepository.save(product);
	    }

	    // Get all
	    public List<Products> getAllProducts() {
	        return productRepository.findAll();
	    }

	    // Get by ID
	    public Products getProductById(int id) {
	        return productRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Product not found"));
	    }

	    // By merchant
	    public List<Products> getProductsByMerchant(int customer_id) {
	        return productRepository.findBycustomerId(customer_id);
	    }

	    // Update
	    public Products updateProduct(int id, Products updated) {
	        Products existing = getProductById(id);

	        existing.setName(updated.getName());
	        existing.setDescription(updated.getDescription());
	        existing.setAmount(updated.getAmount());
	        existing.setCurrency(updated.getCurrency());
	        existing.setCustomerId(updated.getCustomerId());

	        return productRepository.save(existing);
	    }

	    // Delete
	    public void deleteProduct(Integer id) {
	    	productRepository.deleteById(id);
	    }

	    // Search
	    public List<Products> searchProducts(String keyword) {
	        return productRepository.findByNameContainingIgnoreCase(keyword);
	    }

}
