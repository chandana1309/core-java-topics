package com.languagefundamentals;

class Address {
	 int flatno = 123;
	 String street = "LB Nagar";
	 String city = "Hyderabad";
	 double pincode = 500074;
	 
 }
public class Employee {
	int eid = 533;
	String ename = "Chandana";
	double esal = 2300000;
	Address eaddress = new Address();

	public static void main(String[] args) {
		Employee e = new Employee();
		System.out.println("Employee Id : " + e.eid);
		System.out.println("Employee name : " + e.ename);
		System.out.println("Employee salary : " + e.esal);
		System.out.println("flatno : " + e.eaddress.flatno);
		System.out.println("streetno : " + e.eaddress.street);
		System.out.println("city : " + e.eaddress.city);
		System.out.println("pincode : " + e.eaddress.pincode);
		
	}

}
