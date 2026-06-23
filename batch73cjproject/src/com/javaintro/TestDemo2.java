package com.javaintro;

public class TestDemo2 {

	static String org_name ;

	
	static{
		System.out.println("static block loaded");
		}

	public static void main(String[] args) {
		System.out.println("main method started");
		org_name = "Vcube";

		System.out.println("main method ended");
		
		
		
	}
	static{
		System.out.println("static block ended =" + org_name);

		}

}

