package arrays;

import java.util.Scanner;

public class StrongNum {

	public static void main(String[] args) {

		System.out.println("Enter a number :");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		int temp=n;
		int sum=0;
		int rem=0;
		
		while(temp>0) {
			rem=temp%10;
			int fact=1;
			for(int i=1;i<=rem;i++) {
				fact=fact*i;
				
			}
			sum=sum+fact;
			temp=temp/10;
			
		}
		if(n==sum) {
			System.out.println("given number is Strong number");
		}else {
			System.out.println("given number is not Strong number");
		}
			
		}
		
	}


