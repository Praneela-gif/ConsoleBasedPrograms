package arrays;

import java.util.Scanner;

public class RemoveZeroes {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String :");
		String str=sc.nextLine();
		
		char[] c=str.toCharArray();
		for(char c1:c) {
		if(c1!='0') {
			System.out.print(c1+"");
		}
		}
		
	}

}
