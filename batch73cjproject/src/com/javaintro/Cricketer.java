package com.javaintro;

public class Cricketer {

	// Declaration
	// instance data
	int jno;
	String jname;

	// static data
	static int countryid;
	static String countryname;

	public static void main(String[] args) {
		System.out.println("  Main Method Started ");
		System.out.println("Representing Indian Cricket team");

		// Acessing the instance data
				// we cannot access the instance data in static area.
				// cannot make a static reference to the non-static field
				// so we need to create a object
				// LHS :class name and object reference variable
				// RHS : keyword and constructor calling
				System.out.println("Object one info");
				Cricketer msd = new Cricketer();// object creation
				// Cricketer is a class name
				// msd is a object reference variable
				// = is a assignment operators
				// new is a key word to create an object
				// Cricketer(); is a constructor calling
				// Now Accessing the instance data by using object reference variable(object
				// creation)
				// Accessing the static data
//				assigning the value for static data 
				countryid = 91;
				countryname = "INDIA";
				System.out.println("countryid :" + countryid);
				System.out.println("countryname :" + countryname);

//				time to intializing data to instance variables
				msd.jno = 7;
				msd.jname = "Mahendra Singh Dhoni";
				System.out.println("jersey number=" + msd.jno);
				System.out.println("Cricketer name = " + msd.jname);

//				creating another object 
				System.out.println("Object 2 to info.............");
				 Cricketer vk = new Cricketer();
				 vk.jno = 18;
			     vk.jname = "VIRAT KOHLI";
				 System.out.println("countryid =" + countryid);
				 System.out.println("countryname =" + countryname);
				 System.out.println("jerseynumber =" + vk.jno);
				 System.out.println("Cricketername =" +vk.jname);

	}

}
