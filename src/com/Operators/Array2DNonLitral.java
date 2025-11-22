package com.Operators;

public class Array2DNonLitral {
	public static void Array2DNonliteral() {
	//	int b[][]= {{30,50,60,70},{20,20,10,60,90},{20,90,80,60},{50,50,10,30,20}};
		int b[][]=new int[6][6];
		b[0][5]=80;
		b[1][2]=20;
		b[3][3]=40;
		b[2][4]=45;
		b[1][0]=70;
		System.out.println("=================row Length & index==========");
		System.out.println("b.length");
		System.out.println("b.length-1");
		
		System.out.println("================ column length & index=======");
		System.out.println("b[0][0].length");
		System.out.println("b[0][0].length-1");
		System.out.println("===================method1================");
		System.out.println(b[0][2]);
		System.out.println(b[2][0]);
		System.out.println(b[1][2]);
		System.out.println(b[1][0]);
		System.out.println("==============method2============");
		for(int i=0;i<=6;i++) {
			for(int j=0;j<6;j++) {
				System.out.print(b[i][j]+",");
				
			}
			System.out.println("");
			System.out.println("====================method 3=========================");
			for(int row[]:b) {
				for(int col:row) {
					System.out.print(col+",");
					
				}
				System.out.println("");		
			}}}
			public static void main(String[]args) {
				Array2DNonliteral();
				
			
			
		}
				
		
		
		
		
		
		
		
		
	}


