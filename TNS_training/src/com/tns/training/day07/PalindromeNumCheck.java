package com.tns.training.day07;

public class PalindromeNumCheck {
		
		//Check whether the number is Palindrome or not!!
		public static boolean isPalindrome(int num) {
			
			
			int rev=0;
			int dummynum = num;
			
			while(num != 0) {
				rev = rev *10  + num % 10;
				num /= 10;
			}
			return dummynum == rev;
			
		}
		
		// check whether the String is Palindrom or not
		
		public static boolean isPalindrome(String str) 
		{
			String rev;
			rev = new StringBuffer(str).reverse().toString();
			return str.equals(rev);
			
		}

}

