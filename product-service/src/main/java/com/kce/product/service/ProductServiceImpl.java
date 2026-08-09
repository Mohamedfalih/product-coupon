package com.kce.product.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kce.product.entity.Product;
import com.kce.product.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService{


	private ProductRepository productRepository;
	
	public ProductServiceImpl(@Autowired ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}
	
	@Override
	public Product save(Product product) {
		
		return productRepository.save(product);
	}

	@Override
	public Product update(Product product,int pid) {
		Optional<Product> productContainer = productRepository.findById(pid);
		Product _product;
		if(productContainer.isPresent()) {
			_product = productContainer.get();
			_product.setProductName(product.getProductName());
			_product.setQuantity(product.getQuantity());
			_product.setDescription(product.getDescription());
			_product.setPrice(product.getPrice());
			productRepository.save(_product);
		}
		return product;
	}

	@Override
	public void delete(int pid) {
		Optional<Product> productContainer = productRepository.findById(pid);
		Product _product;
		if(productContainer.isPresent()) {
			_product = productContainer.get();
			productRepository.delete(_product);
		}
	}

	@Override
	public Product findById(int pid) {
		
		Optional<Product> productContainer = productRepository.findById(pid);
		Product _product=null;
		if(productContainer.isPresent()) {
			_product = productContainer.get();
		}
		return _product;
	}

	@Override
	public List<Product> findAll() {
		
		return productRepository.findAll();
	}
	
}
