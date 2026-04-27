package practice;

import java.util.Arrays;
import java.util.Scanner;

public class AnagramStringEx {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a String :");
		String s1=sc.nextLine();
		System.out.println("enter a String :");
		String s2=sc.nextLine();
		
		char[] c1=s1.toCharArray();
		Arrays.sort(c1);
		String k1=new String(c1);
		char[] c2=s2.toCharArray();
		Arrays.sort(c2);
		String k2=new String(c2);
		
		if(k1.equals(k2)) {
			System.out.println("Anagram");
		}else {
			System.out.println("not an anagram");
		}
		
		
	}

}
