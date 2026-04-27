package Patterns;

public class NumbersEx1 {
	
//	1 2 3 4 5
//	 2 3 4 5
//	  3 4 5
//	   4 5
//	    5
	 

	public static void main(String[] args) {
		
		
		
		for(int i=1;i<=5;i++) {
			
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			int a=0;
			for(int k=i;k<=5;k++) {
				System.out.print(k+" ");
//				a++;
			}
			
			System.out.println();
			
			
		}
	}

}
