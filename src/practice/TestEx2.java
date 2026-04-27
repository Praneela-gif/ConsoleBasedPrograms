package practice;

import practice.TestEx1;

class A {
	A() {
		System.out.print("A");
	}

}

class B extends A {
	B() {
		System.out.println("B");
	}
}

public class TestEx2 {

	public static void main(String[] args) {
		new B();//AB
	}
}
