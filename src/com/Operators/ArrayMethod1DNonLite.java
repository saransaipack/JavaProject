package com.Operators;

public class ArrayMethod1DNonLite {
	public static void array1D_NonLiteral() {
		
	String a[]=new String[7];
	a[0]= "saranya";
	a[2]="shivanya";
	a[4]="sami";
	a[6]="samidurai";
	System.out.println("===============index&length==============");
	System.out.println(a.length);
	System.out.println(a.length-1);
	System.out.println("===============method1==========");
	System.out.println(a[0]);
	System.out.println(a[2]);
	System.out.println(a[3]);
	System.out.println("============================method 2===========");
	for (String names:a) {
		System.out.println(names);
	}
	for(int i=0;i<=a.length;i++) {
		System.out.println(a[i]);
	}}
	public static void main(String[]args) {
		 array1D_NonLiteral();
		
	}
	
	

}
