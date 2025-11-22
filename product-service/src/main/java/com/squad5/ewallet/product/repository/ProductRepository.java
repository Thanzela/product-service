package com.squad5.ewallet.product.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.squad5.ewallet.product.entity.Products;

@Repository
public interface ProductRepository extends JpaRepository<Products, Integer> {
	
	 List<Products> findBycustomerId(Integer customerId);

	    List<Products> findByNameContainingIgnoreCase(String keyword);

}
