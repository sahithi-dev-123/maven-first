package com.mvn.first;

public class Cartify {
	
	private int count;
	private Computer com;
	
	public Cartify()
	{
		System.out.println("Cart created");
	}
	
	public Cartify(int count)
	{
		this.count=count;
		System.out.println("Cart created with count");
	}
	
	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}
	
	public Computer getCom() {
		return com;
	}

	public void setCom(Computer com) {
		this.com = com;
	}

	public void add()
	{
		com.addToCart();
		System.out.println("Added to Cart");
	}

}
