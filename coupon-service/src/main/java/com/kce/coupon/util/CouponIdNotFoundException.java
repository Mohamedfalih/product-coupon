package com.kce.coupon.util;

public class CouponIdNotFoundException extends RuntimeException{

	private int couponId;

	public CouponIdNotFoundException(int couponId) {
		super();
		this.couponId = couponId;
	}

	@Override
	public String toString() {
		return "Coupon with id:" + couponId + " not found!";
	}
}
