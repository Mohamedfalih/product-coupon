package com.kce.coupon.controller;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.kce.coupon.model.ErrorDetails;
import com.kce.coupon.util.CouponIdNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleGlobalException(Exception ex, WebRequest request){
		ErrorDetails errrorDetails = new ErrorDetails(new Date(),ex.getMessage(),request.getDescription(false));
		return new ResponseEntity<>(errrorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(CouponIdNotFoundException.class)
	public ResponseEntity<?> handleCouponIdNotFoundException(Exception ex, WebRequest request){
		ErrorDetails errrorDetails = new ErrorDetails(new Date(),ex.toString(),request.getDescription(false));
		return new ResponseEntity<>(errrorDetails, HttpStatus.NOT_FOUND);
	}
	
}
