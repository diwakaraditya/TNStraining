package com.tns.training.day08;

public interface ChildInterface extends ParentInterface {
	void show(); //declared parent interface default method as abstarct 
	
	default void show() {
		
	}

}
