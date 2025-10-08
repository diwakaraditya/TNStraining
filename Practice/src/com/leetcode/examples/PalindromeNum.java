package com.leetcode.examples;

import java.util.*;
public class PalindromeNum {
	
	
	public static boolean isPalindrome(int x) {
	       
	       if(x<0){
	        return false;
	       }

	       int original = x;
	       int rev = 0;

	       while(x !=0 )
	       {
	        int digit = x % 10;
	        rev = rev * 10 + digit;
	        x = x/10;

	       }
	       return original == rev;

	    }

	    public static void main(String[] args){

	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter a number");
	        int num = sc.nextInt();

	        if(isPalindrome(num)){
	            System.out.println("true");
	        }else{
	            System.out.println("False");
	        }


	    }


}
