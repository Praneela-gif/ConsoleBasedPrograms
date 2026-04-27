package practice;

import java.util.Scanner;

public class PalindromeInteger {

	public static void main(String[] args) {
		System.out.println("Enter a Number :");

		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		int temp=n;
		int rem=0;
		int res=0;
		while(temp>0) {
			rem=temp%10;
			res=res*10+rem;
			temp=temp/10;
		}
		if(n==res){
		System.out.println("palindrome");
	   }else {
		   System.out.println("not palindrome");
	   }
	}

}
