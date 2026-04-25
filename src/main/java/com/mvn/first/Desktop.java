package com.mvn.first;

public class Desktop implements Computer {
	
	

	public Desktop() {
		System.out.println("Desktop created");
	}

	@Override
	public void addToCart() {
		// TODO Auto-generated method stub
		System.out.println("Desktop Added to cart");
	}

}
