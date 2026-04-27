package practice;

class A11 {

	void m2() {
		System.out.println("SS");
	}

	void m1() {
		System.out.println("hii");
	}
}

class B11 extends A11 {
	@Override
	void m1() {
		System.out.println("hello");
	}
}

public class OverLoading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A11 a = new A11();
		a.m1();
		a.m2();
	}

}
