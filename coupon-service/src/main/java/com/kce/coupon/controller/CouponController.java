package com.kce.coupon.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kce.coupon.entity.Coupon;
import com.kce.coupon.service.CouponService;


@RestController
@RequestMapping("/api/v1/coupon")

public class CouponController {

	private CouponService couponService;

	public CouponController(CouponService couponService) {
		super();
		this.couponService = couponService;
	}
	
	@PostMapping
	public ResponseEntity<Coupon> save(@RequestBody Coupon coupon) {
		
		Coupon _coupon = couponService.save(coupon);
		
		return new ResponseEntity<Coupon>(_coupon,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Coupon>> findAll() {
		
		List<Coupon> couponList = couponService.findAll();
		
		return new ResponseEntity<>(couponList,HttpStatus.OK);
	}
	
	@PutMapping("/{couponId}")
	public ResponseEntity<Coupon> update(@RequestBody Coupon coupon,@PathVariable int couponId) {
		
		Coupon _coupon = couponService.update(coupon,couponId);
		
		return new ResponseEntity<>(_coupon,HttpStatus.OK);
	}
	
	@DeleteMapping("/{couponId}")
	public ResponseEntity<Coupon> delete(@PathVariable int couponId) {
		
		couponService.delete(couponId);
		
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@GetMapping("/{couponCode}")
	public ResponseEntity<Coupon> findByCouponCode(@PathVariable String couponCode) {
		
		Coupon _coupon = couponService.findByCouponCode(couponCode);
		
		return new ResponseEntity<>(_coupon,HttpStatus.OK);
	}
}
