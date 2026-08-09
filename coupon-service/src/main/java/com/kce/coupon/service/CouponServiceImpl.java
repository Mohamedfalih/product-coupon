package com.kce.coupon.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kce.coupon.entity.Coupon;
import com.kce.coupon.repository.CouponRepository;
import com.kce.coupon.util.CouponIdNotFoundException;

@Service
public class CouponServiceImpl implements CouponService {

	private CouponRepository couponRepository;
	
	
	public CouponServiceImpl(@Autowired CouponRepository couponRepository) {
		super();
		this.couponRepository = couponRepository;
	}

	@Override
	public Coupon save(Coupon coupon) {
		
		return couponRepository.save(coupon);
	}

	@Override
	public Coupon update(Coupon coupon, int couponId) {
		Optional<Coupon> couponContainer = couponRepository.findById(couponId);
		Coupon _coupon;
		if(couponContainer.isPresent()) {
			_coupon = couponContainer.get();
			
			_coupon.setCouponCode(coupon.getCouponCode());
			_coupon.setDiscount(coupon.getDiscount());
			
			couponRepository.save(_coupon);
		}
		else {
			throw new CouponIdNotFoundException(couponId);
		}
		return coupon;
	}

	@Override
	public void delete(int couponId) {
		
		Optional<Coupon> couponContainer = couponRepository.findById(couponId);
		Coupon _coupon;
		if(couponContainer.isPresent()) {
			_coupon = couponContainer.get();
			couponRepository.delete(_coupon);
		}
		else {
			throw new CouponIdNotFoundException(couponId);
		}
	}

	@Override
	public Coupon findByCouponCode(String couponCode) {
		Optional<Coupon> couponContainer = couponRepository.findByCouponCode(couponCode);
		Coupon _coupon=null;
		if(couponContainer.isPresent()) {
			_coupon = couponContainer.get();
		}
		else {
			throw new CouponIdNotFoundException(0);
		}
		return _coupon;
	}

	@Override
	public List<Coupon> findAll() {
		return couponRepository.findAll();
	}
}
