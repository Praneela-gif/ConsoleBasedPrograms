package practice;

import java.util.LinkedHashMap;
import java.util.Map;

public class TargetEx1 {

	public static void main(String[] args) {
		int[] n = { 1, 2, 2, 3, 4 };
		int target = 5;

		int complement = 0;
		Map<Integer, Integer> m = new LinkedHashMap<>();

		for (int i = 0; i < n.length; i++) {
			complement = target - n[i];
			if (m.containsKey(complement)) {
				System.out.print("("+n[i] + "," + complement+")");

			}
			m.put(n[i], i);
		}

	}

}
