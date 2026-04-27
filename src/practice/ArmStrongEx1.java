package practice;

import java.util.Scanner;

public class ArmStrongEx1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();

		if (IsArmstrong(n)) {
			System.out.println("given number is armstrong");
		} else {
			System.out.println("given number is not armstrong");
		}

	}

	public static boolean IsArmstrong(int n) {
		boolean status = false;

		int power = 0;
		int temp = n;
		int sum = 0;
		int digit = 0;
		while (temp > 0) {
			temp = temp / 10;
			power++;

		}
		temp = n;
		while (temp > 0) {
			digit = temp % 10;
			 sum += Math.pow(digit, power);
			 temp = temp / 10;

//			int result = 1;
//			for (int i = 1; i <= power; i++) {
//				result = result * digit;
//			}
//			sum += result;
//			temp = temp / 10;
		}
		if (n == sum) {
			return true;
		}
		return status;

	}

}
