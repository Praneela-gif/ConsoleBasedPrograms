package practice;

import java.util.Scanner;

public class PalindromeStrings {

	public static void main(String[] args) {
		System.out.println("Enter a String :");
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String res="";
		
		
		for(int i=s.length()-1;i>=0;i--) {
			res+=s.charAt(i);
		}
		if(res.equalsIgnoreCase(s)) {
			System.out.println("palindrome");
		}else {
			System.out.println("not palindrome");
		}
	}
}
