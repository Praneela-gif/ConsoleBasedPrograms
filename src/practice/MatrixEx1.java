package practice;

public class MatrixEx1 {

	public static void main(String[] args) {
		int[][] n = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		int sum = 0;
		for (int i = 0; i < n.length; i++) {
			int max = n[i][0];

			int temp = 0;
			for (int j = 1; j < n[i].length; j++) {

				if (n[i][j] > max) {
					max = n[i][j];
				}
			}
			sum += max;
		}
		System.out.println(sum + " ");
	}

}
