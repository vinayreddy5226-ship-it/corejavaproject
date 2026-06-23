package com.javaintro;

public class Soccer {

//	Declaration

//	instance data

	int jno;
	String name;

	// static data
	static String countrycode;
	static String countryname;

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("WELCOME TO FIFA WORLD CUP");

//		Cannot make a static reference to the non-static field jno
//		we need to create an object to access the instance data
//		Intialize static data
		countrycode = "POR";
		countryname = "Portugal";

		Soccer cr = new Soccer();
//		intialize the values 

		cr.jno = 7;
		cr.name = "CRISTIANO RONALDO";

		System.out.println("object 1 info......................");
		System.out.println("countrycode :" + countrycode);
		System.out.println("countryname :" + countryname);
		System.out.println("jerseyno :" + cr.jno);
		System.out.println("footballer.name :" + cr.name);

		Soccer gk = new Soccer();
//		intialize the values 

		gk.jno = 22;
		gk.name = "DIOGO COSTA";
		System.out.println("object 2 info......................");
		System.out.println("countrycode :" + countrycode);
		System.out.println("countryname :" + countryname);
		System.out.println("jerseyno :" + gk.jno);
		System.out.println("footballer.name :" + gk.name);
		Soccer rd = new Soccer();
//		intialize the values 

		rd.jno = 3;
		rd.name = "RUBEN DIAS";

		System.out.println("object 3 info......................");
		System.out.println("countrycode :" + countrycode);
		System.out.println("countryname :" + countryname);
		System.out.println("jerseyno :" + rd.jno);
		System.out.println("footballer.name :" + rd.name);

		Soccer jc = new Soccer();
//		intialize the values 

		jc.jno = 20;
		jc.name = "JOAO CANCELO";
		System.out.println("object 4 info......................");
		System.out.println("countrycode :" + countrycode);
		System.out.println("countryname :" + countryname);
		System.out.println("jerseyno :" + jc.jno);
		System.out.println("footballer.name :" + jc.name);

//		intializing another team

		countrycode = "ARG";
		countryname = "Argentina";

		Soccer lm = new Soccer();
//		intialize the values 

		lm.jno = 10;
		lm.name = "LIONEL MESSI";

		System.out.println("object 5 info......................");
		System.out.println("countrycode :" + countrycode);
		System.out.println("countryname :" + countryname);
		System.out.println("jerseyno :" + lm.jno);
		System.out.println("footballer.name :" + lm.name);

		Soccer em = new Soccer();
//		intialize the values 

		em.jno = 23;
		em.name = "EMILIANO MARTINEZ";
		System.out.println("object 6 info......................");
		System.out.println("countrycode :" + countrycode);
		System.out.println("countryname :" + countryname);
		System.out.println("jerseyno :" + em.jno);
		System.out.println("footballer.name :" + em.name);
		Soccer nh = new Soccer();
//		intialize the values 

		nh.jno = 26;
		nh.name = "NAHUEL MOLINA";

		System.out.println("object 7 info......................");
		System.out.println("countrycode :" + countrycode);
		System.out.println("countryname :" + countryname);
		System.out.println("jerseyno :" + nh.jno);
		System.out.println("footballer.name :" + nh.name);

		Soccer ja = new Soccer();
//		intialize the values 

		ja.jno = 9;
		ja.name = "JULIAN ALVAREZ";
		System.out.println("object 8 info......................");
		System.out.println("countrycode :" + countrycode);
		System.out.println("countryname :" + countryname);
		System.out.println("jerseyno :" + ja.jno);
		System.out.println("footballer.name :" + ja.name);

		Soccer rc = new Soccer();
//		intialize the values 

		ja.jno = 13;
		ja.name = "CHRISTIAN ROMERO";
		System.out.println("object 9 info......................");
		System.out.println("countrycode :" + countrycode);
		System.out.println("countryname :" + countryname);
		System.out.println("jerseyno :" + rc.jno);
		System.out.println("footballer.name :" + rc.name);
	}

}
