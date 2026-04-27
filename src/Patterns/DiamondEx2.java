package Patterns;

public class DiamondEx2 {

	
	    public static void main(String[] args) {
	        int n = 4; // height of the top pyramid

	        // Upper half (including middle)
	        for (int i = 1; i <= n; i++) {
	            // spaces
	            for (int s = i; s < n; s++) {
	                System.out.print("  ");
	            }

	            // descending numbers
	            for (int j = i; j >= 1; j--) {
	                System.out.print(j+" ");
	            }

	            // ascending numbers (start from 2)
	            for (int j = 2; j <= i; j++) {
	                System.out.print(j+" ");
	            }

	            System.out.println();
	        }

	        // Lower half
	        for (int i = n - 1; i >= 1; i--) {
	            // spaces
	            for (int s = n; s > i; s--) {
	                System.out.print("  ");
	            }

	            // descending numbers
	            for (int j = i; j >= 1; j--) {
	                System.out.print(j+" ");
	            }

	            // ascending numbers
	            for (int j = 2; j <= i; j++) {
	                System.out.print(j+" ");
	            }

	            System.out.println();
	        }
	    }
	}
