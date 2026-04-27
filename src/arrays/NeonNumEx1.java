package arrays;

import java.util.Scanner;

public class NeonNumEx1 {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number :");
		int n=sc.nextInt();
		
		
		int temp=n*n;
		int rem=0;
		int res=0;
		while(temp>0) {
			rem=temp%10;
			res+=rem;
			temp=temp/10;
		}
		if(res==n) {
			System.out.println("given umber is a neon number");
		}else {
			System.out.println("given number is not a neon number");
		}
		
	}

}
