package com.practice;

public class Shape {
	public void area() {
		System.out.println("Area of shape is undefined: ");
		
	}

}

class Circle extends Shape{
	private double radius;
	
	public Circle (double radius){
		this.radius = radius;
		
	}
	
	public void area() {
		double result = Math.PI * radius * radius;
		System.out.println("Area of Circle is "+ result);
	}
	
}

class Rectangle extends Shape{
	private double length;
	private double breadth;
	
	public Rectangle(double length, double breadth) {
		this.length = length;
		this.breadth = breadth;
		
	}
	
	public void area() {
		double result = length * breadth;
		System.out.println("Area of Rectangle is "+ result);
	}
}
