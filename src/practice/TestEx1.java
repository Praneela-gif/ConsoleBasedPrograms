package practice;

public class TestEx1 {
	public void method(Object o) {
		System.out.println("Object");
	}

	public void method(String s) {
		System.out.println("String");
	}

	public static void main(String[] args) {
		
		TestEx1 t = new TestEx1();
		t.method(null);// String

//		Integer a = 100;
//		Integer b = 100;
//		Integer x = 200;
//		Integer y = 200;
//		System.out.println(a == b);//true
//		System.out.println(x == y);//false

//		int i = 0;
//		while (i++ < 5) {
//			System.out.print(++i + " ");//2 4 6
//}

//		for (char c = 'A'; c < 'D'; c++) {
//			System.out.print(c + 1 + " ");//66 67 68
//		}
//		String a = "hello";
//		String b = "hel" + "lo";
//		String c = "hel";
//		String d = c + "lo";
//		System.out.println(a == b);//true
//		System.out.println(a == d);//false
	}

	
		
	}


