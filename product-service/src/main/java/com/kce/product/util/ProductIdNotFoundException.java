package com.kce.product.util;

public class ProductIdNotFoundException extends RuntimeException{

	private int pid;

	public ProductIdNotFoundException(int pid) {
		super();
		this.pid = pid;
	}

	@Override
	public String toString() {
		return "Product with id:" + pid + " not found!";
	}
}
