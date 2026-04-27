package practice;

public class UniqueNumber {

	public static void main(String[] args) {

//		Find the unique number in an array
//		­­Given an array where every number except one repeats twice, find the one non-repeated number.

		int[] n = { 1, 2, 3, 2, 1 };
		
		for (int i = 0; i < n.length; i++) {
			int count = 0;
			for (int j = 0; j < n.length; j++) {
				if (i != j && n[i] == n[j]) {
					count++;
					break;
				}
			}
				if (count == 0) {
					System.out.println("unique" + n[i]);
					break;
				}
			}

		}
	}




