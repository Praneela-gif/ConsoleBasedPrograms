package Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class CharCount {

	public static void main(String[] args) {
		String s="javaa";
		

		Map<Character,Integer> map= new HashMap<>();
		
		char[] c=s.toCharArray();
		for(char c1:c) {
			if(map.containsKey(c1)) {
				map.put(c1, map.get(c1)+1);
				
			}else {
				map.put(c1, 1);
			}
			
		}
		Set<Entry<Character,Integer>> entry=map.entrySet();
		for(Entry<Character,Integer> e:entry) {
			System.out.println(e.getKey()+"->"+e.getValue());
		}
	}

}
