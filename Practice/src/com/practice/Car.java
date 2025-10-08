package com.practice;

public class Car {
	
	private String brand;
	private String model;
	private double price;
	
	public Car(String brand, String model, double price) {
		
		this.brand = brand;
		this.model = model;
		this.price = price;
	}
	
	
	public void displayDetails() {
			System.out.println("Brand: "+ brand + ", Model: "+ model + ", Price: "+ price);
			
	}
	



}
	


