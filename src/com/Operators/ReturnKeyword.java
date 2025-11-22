package com.Operators;

import java.util.Scanner;

public class ReturnKeyword {
	
	int addition() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your num1");
		int num1=scan.nextInt();
		System.out.println("num1:"+num1);
		
		System.out.println("Enter your num2");
		int num2=scan.nextInt();
		System.out.println("num1:"+num2);
		return num1+num2;
	}
	int subtraction() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your num1");
		int num1=scan.nextInt();
		System.out.println("num1:"+num1);
		
		System.out.println("Enter your num2");
		int num2=scan.nextInt();
		System.out.println("num1:"+num2);
		return num1-num2;
	}
		public static void main(String[]args) {
			ReturnKeyword r=new ReturnKeyword();
			int result=r.addition();
			if(result==30) {
System.out.println("valid");
			}else {
				System.out.println("invalid");
				
			}
			int result1=r.subtraction();
			if(result1==20) {
				System.out.println("valid");
			}
			else {
				System.out.println("invalid");
			}
		}
		
		
		
	}
		
	

	
	
	

