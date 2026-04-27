package practice;

import java.util.Scanner;

public class PalindromeStringEx {

	public static void main(String[] args) {

		System.out.println("Enter a String :");
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String rev="";
		
		
		for(int i=s.length()-1;i>=0;i--) {
			rev+=s.charAt(i);
		}
		if(s.equalsIgnoreCase(rev)) {
			System.out.println("palindrome");
		}else {
			System.out.println("not palindrome");
		}
		
		
	}

}
