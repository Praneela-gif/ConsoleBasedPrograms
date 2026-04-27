package stringsEx;

import java.util.Scanner;

public class UppertoLowerEx {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String :");
		String s=sc.nextLine();
		
		String upper=s.toLowerCase();
		String lower=s.toUpperCase();
		System.out.print(upper+" ");
		System.out.println(lower);
		
		
	}

}
