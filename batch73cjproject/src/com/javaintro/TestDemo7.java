package com.javaintro;


	public class TestDemo7 {
		void method1() {
			method2();
			System.out.println("method1 is called ");
		}
		void method2() {
			System.out.println("method2 is called ");
			method3();
		}
		static void method3() {
			method4();
			System.out.println("method4 is called ");
		}
		static void method4() {
			TestDemo7 t = new TestDemo7();
			t.method5();
			System.out.println("method4 is called ");
		}
		void method5() {
			method6();
			System.out.println("method5 is called ");
		}
		static void method6() {
			System.out.println("method6 is called ");
		}
		public static void main(String[] args) {
			System.out.println("main method strated ");
			TestDemo7 t = new TestDemo7();
			t.method1();
		}
	}

	

