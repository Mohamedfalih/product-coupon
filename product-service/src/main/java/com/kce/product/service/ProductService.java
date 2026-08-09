package com.kce.product.service;

import java.util.List;

import com.kce.product.entity.Product;

public interface ProductService {
	
	public Product save(Product product);
	
	public Product update(Product product,int pid);
	
	public void delete(int pid);
	
	public Product findById(int pid);
	
	public List<Product> findAll();

}
