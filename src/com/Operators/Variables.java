package com.Operators;

public class Variables {
	
		String name;
		int a;
		public void method1() {
			System.out.println(name);
			System.out.println(a);
		a=90;
		name="shivanya";
		a=80;
		
		System.out.println(name);
		System.out.println(a);
		}
	public static void main(String[]args) {
		
		Variables v=new Variables();
		v.method1();
	}
			
		
	}


