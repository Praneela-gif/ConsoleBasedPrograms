package Collections;

import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class StackEx1 {

	public static void main(String[] args) {

		Stack<Integer> s=new Stack<>();
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		s.push(50);
		
		System.out.println(s.pop());
		System.out.println(s);
		
	}

}
