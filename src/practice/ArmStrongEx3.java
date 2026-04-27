package practice;

import java.util.Scanner;

public class ArmStrongEx3 {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number :");
		int n=sc.nextInt();
		
		if(isArmStrong(n)) {
			System.out.println("given number is an arm strong number");
		}else {
		System.out.println("given number is not an arm strong number");
		}
		
	}
	public static boolean isArmStrong(int n) {
		boolean status=false;
		int temp=n;
		int power=0;
		int digit=0;
		int sum=0;
		while(temp>0) {
			temp=temp/10;//1234
			power++;
			
		}
		temp=n;
		while(temp>0) {
			digit=temp%10;//1234
			sum+=Math.pow(digit, power);
			temp=temp/10;
		}
		if(n==sum) {
			return true;
		}
		return status;
		
		
		
	}
	

}
