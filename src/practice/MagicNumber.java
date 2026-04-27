package practice;

import java.util.Scanner;

public class MagicNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number :");
		int n=sc.nextInt();
		
		if(n==1 || n%9==1) {
			System.out.println("Magic number");
		}else {
			System.out.println("not a magic number");
		}
	}

}
