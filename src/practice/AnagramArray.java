package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnagramArray {

	public static void main(String[] args) {

		String[] s= {"eat","tea","tan","ate","nat","bat"};
		
		Map<String,List<String>> map=new HashMap<>();
		
		for(String w:s) {
			char[] c=w.toCharArray();
			Arrays.sort(c);
			
			String s1=new String(c);
			
			map.computeIfAbsent(s1, k->new ArrayList()).add(w);
			
			
		}
		System.out.println(map);
	}

}
