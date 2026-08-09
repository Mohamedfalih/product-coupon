package com.kce.coupon.service;

import java.util.List;

import com.kce.coupon.entity.Coupon;

public interface CouponService {

		public Coupon save(Coupon coupon);
		
		public Coupon update(Coupon coupon,int couponId);
		
		public void delete(int couponId);
		
		public Coupon findByCouponCode(String couponCode);
		
		public List<Coupon> findAll();

}
