package com.Operators;

public class ObjectCreationMethod {
public void customerName() {
	System.out.println("Saranya ");
} public void customerAcc() {
	System.out.println("IndianBank ");
}public void customerRole() {
	System.out.println("Accountants");
}public void customerSalary() {
	System.out.println("22000");
}
public static void main(String[]args) {
	ObjectCreationMethod customer=new ObjectCreationMethod();
	customer.customerName();
	customer.customerAcc();
	customer.customerRole();
	customer.customerSalary();
}
}
