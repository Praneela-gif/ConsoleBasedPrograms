package multiThreading;

import java.util.ArrayList;
import java.util.List;

public class CommomnElements {

	public static void main(String[] args) {

		List<Integer> list1=new ArrayList<>();
		list1.add(10);
		list1.add(20);
		list1.add(30);
		list1.add(40);
		List<Integer> list2=new ArrayList<>();
		list2.add(50);
		list2.add(20);
		list2.add(30);
		list2.add(40);
		List<Integer> list3=new ArrayList<>();
		list3.add(70);
//		list3.add(20);
		list3.add(80);
		list3.add(40);
		list3.add(30);
		List<Integer> list4=new ArrayList<>(list1);
		
		System.out.println(list4.retainAll(list2));
//		System.out.println(list4);
		System.out.println(list4.retainAll(list3));
		System.out.println(list4);
//		System.out.println(list4.retainAll(list3));
//		System.out.println(list1);
		
		
	}

}
