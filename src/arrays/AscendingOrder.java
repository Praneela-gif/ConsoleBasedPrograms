package arrays;

public class AscendingOrder {

    public static void main(String[] args) {

        int[] n = {5, 3, 2, 1, 9, 4};

        // Bubble Sort
        for (int i = 0; i < n.length - 1; i++) {
            for (int j = 0; j < n.length - 1 - i; j++) {
                if (n[j] > n[j + 1]) {
                    // swap n[j] and n[j+1]
                    int temp = n[j];
                    n[j] = n[j + 1];
                    n[j + 1] = temp;
                }
            }
        }

        // Print sorted array
        for (int i = 0; i < n.length; i++) {
            System.out.print(n[i] + " ");
        }
    }
}
