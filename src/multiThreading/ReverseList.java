package multiThreading;

import java.util.ArrayList;
import java.util.List;

public class ReverseList {

	public static void main(String[] args) {

		List<Integer> list1=new ArrayList<>();
		list1.add(10);
		list1.add(20);
		list1.add(30);
		list1.add(40);
		List<Integer> list2=new ArrayList<>();
		for(int i=list1.size()-1;i>=0;i++) {
			list2.add(list1.get(i));
			
		}
		System.out.println(list2);
		
	}

}
