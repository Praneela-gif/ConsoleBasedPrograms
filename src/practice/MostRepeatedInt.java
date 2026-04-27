package practice;

public class MostRepeatedInt {

	public static void main(String[] args) {
		int[] n = { 2, 3, 2, 1, 3, 4, 1, 5, 1 };
		int maxCount = 0;
		int mostRepeated = n[0];

		for (int i = 0; i < n.length; i++) {
			int count = 1;
			for (int j = i + 1; j < n.length; j++) {
				if (n[i] == n[j]) {
					count++;
				}
			}
			if (count > maxCount) {
				maxCount = count;
				mostRepeated = n[i];
			}
		}

		System.out.println("Most repeated integer: " + mostRepeated);
	}
}
