package Collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapEx {

	public static void main(String[] args) {
		int a[]=new int[Integer.MAX_VALUE];
		for(int i=0;i<a.length;i++)System.out.println(i);
		Map<Integer,Integer> map=new HashMap<>();
		int count=map.get("java");
		System.out.println(count);
	}

}
