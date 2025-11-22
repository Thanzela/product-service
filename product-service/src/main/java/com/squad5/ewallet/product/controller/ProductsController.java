package com.squad5.ewallet.product.controller;

import org.springframework.web.bind.annotation.RestController;

import com.squad5.ewallet.product.entity.Products;
import com.squad5.ewallet.product.service.ProductserviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("api/products")
public class ProductsController {
	

	@Autowired
	ProductserviceImpl service;
	
	@GetMapping
	public String test() {
	    return "Product API Working";
	}
	
    @PostMapping("/createProduct")
    public String create(@RequestBody Products Products) {
        try {
        	service.createProduct(Products);
        }
        catch(Exception e) {
        	 return "Failed" + e.getMessage();
        }
         return "Created product Successfully!";
        
    }

    @GetMapping("/all")
    public List<Products> all() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public Products getById(@PathVariable int id) {
        return service.getProductById(id);
    }

    @GetMapping("/merchant/{customer_id}")
    public List<Products> getByMerchant(@PathVariable Integer customer_id) {
        return service.getProductsByMerchant(customer_id);
    }

    @PutMapping("updateProduct/{id}")
    public Products update(@PathVariable int id, @RequestBody Products Products) {
        return service.updateProduct(id, Products);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.deleteProduct(id);
        return "Products deleted";
    }

    @GetMapping("/search")
    public List<Products> search(@RequestParam String keyword) {
        return service.searchProducts(keyword);
    }
	
	

}
