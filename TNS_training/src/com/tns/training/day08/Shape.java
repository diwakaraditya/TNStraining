
package com.tns.training.day08;

public abstract class Shape {
	
	//abstract class
	protected float side;
	
	abstract void calArea();
	
	public void show() {
		System.out.println("Concrte Method");
	}

}
