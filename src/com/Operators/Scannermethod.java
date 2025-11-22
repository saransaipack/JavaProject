package com.Operators;

import java.util.Scanner;

public class Scannermethod {

	void addition() {
		Scanner scan=new Scanner(System.in) ;
		System.out.println("Enter your name:");
		String name=scan.nextLine();
		System.out.println("username:"+name);
		
		System.out.println("Enter your age");
		int age=scan.nextInt();
		System.out.println("user Age:"+age);
		
		if(age<=18) {
			System.out.println("minor");
		}else {
			System.out.println("major");
		}	
		System.out.println("enter your password");
		String password=scan.next();
		System.out.println("user password:"+password);
		
	}		
				
		public static void main(String[]args) {
			Scannermethod sm=new Scannermethod();
			sm.addition();
			
		}
	}
	
	

