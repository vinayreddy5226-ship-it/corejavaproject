package com.javaintro.garbage;

class Employee {
	int empId;
	String empName;

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");

	}
}

public class TestEmploye {

	public static void main(String[] args) {
		System.out.println("main method started");
		Employee e1 = new Employee();
		Employee e2 = new Employee();
		Employee e3 = new Employee();
		System.out.println(e1);
		System.out.println(e2);
		System.out.println(e3);

//		 nullifying the objects

		e1 = null;

//		 Re-assigning the object
		Employee e4 = new Employee();
		System.out.println(e4);

		e4 = e2;

		System.out.println(e2);
		System.out.println(e4);
// runs the garbage collector in the java virtual machine.
		System.gc();

		System.out.println("main method ended");
	}

}
