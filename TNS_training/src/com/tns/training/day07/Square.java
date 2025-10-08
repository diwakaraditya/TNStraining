package com.tns.training.day07;

public class Square extends Shape {
	private double side;
	
	public Square() {
		super();
	}
	public Square(double side) {
		super();
		this.side= side;
		
	}
	//override draw method for square
	@Override
	public void draw()
	{
		System.out.println("Drawing a Square with side:" + side);
	}
	

}
