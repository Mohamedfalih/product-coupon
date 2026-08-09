package com.kce.product.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kce.product.dto.Coupon;
import com.kce.product.entity.Product;
import com.kce.product.feignclient.CouponFeign;
import com.kce.product.model.ErrorDetails;
import com.kce.product.service.ProductService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/api/v1/product")

public class ProductController {

	private ProductService productService;
	private CouponFeign couponFeign;
	
	public ProductController(@Autowired ProductService productService,@Autowired CouponFeign couponFeign) {
		super();
		this.productService = productService;
		this.couponFeign = couponFeign;
	}
	
	@PostMapping
	public ResponseEntity<Product> save(@RequestBody Product product) {
		
		Product _product = productService.save(product);
		
		return new ResponseEntity<Product>(_product,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Product>> findAll() {
		
		List<Product> productList = productService.findAll();
		
		return new ResponseEntity<>(productList,HttpStatus.OK);
	}
	
	@PutMapping("/{pid}")
	public ResponseEntity<Product> update(@RequestBody Product product,@PathVariable int pid) {
		
		Product _product = productService.update(product,pid);
		
		return new ResponseEntity<>(_product,HttpStatus.OK);
	}
	
	@DeleteMapping("/{pid}")
	public ResponseEntity<Product> delete(@PathVariable int pid) {
		
		productService.delete(pid);
		
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@GetMapping("/{pid}")
	public ResponseEntity<Product> findById(@PathVariable int pid) {
		
		Product _product = productService.findById(pid);
		
		return new ResponseEntity<>(_product,HttpStatus.OK);
	}
	
	@GetMapping("/{pid}/{couponCode}")
	@CircuitBreaker(name="product-service",fallbackMethod="handleError")
	public ResponseEntity<Product> findByCouponCode(@PathVariable int pid,@PathVariable String couponCode) {
		
		Coupon coupon = couponFeign.findByCouponCode(couponCode).getBody();
		Product _product = productService.findById(pid);
		
		_product.setPrice(_product.getPrice() - coupon.getDiscount());
		return new ResponseEntity<Product>(_product,HttpStatus.OK);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleGlobalException(Exception ex){
		ErrorDetails errrorDetails = new ErrorDetails(new Date(),ex.getMessage(),ex.getMessage());
		return new ResponseEntity<>(errrorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
