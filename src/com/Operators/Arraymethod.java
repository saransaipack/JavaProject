package com.Operators;

public class Arraymethod {
public static void main(String[]args) {
	int a[]= {50,20,10,5,20};
	System.out.println("==============length & index===================");
	System.out.println(a.length);
	System.out.println(a.length-1);
	System.out.println("=================method 1==============");
	System.out.println(a[0]);
	System.out.println(a[4]);
	System.out.println(a[2]);
	System.out.println("======================method 2=========");
	for(int i=0;i<=a.length;i++) {
		System.out.println(a[i]);
	}
	System.out.println("===================method 3===============");
	for(int even:a) {
		System.out.println(even);
	
}
	

}}

