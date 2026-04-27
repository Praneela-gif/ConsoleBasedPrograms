package practice;

import java.util.Scanner;

public class ArmStrongEx2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();

		if (isArmStrong(n)) {
			System.out.println("given number is ArmStrong");
		} else {
			System.out.println("given number is not an ArmStrong");

		}

	}

	public static boolean isArmStrong(int n) {

		boolean status = false;
		int temp = n;
		int power = 0;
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
			temp = temp /10;
		}
		if (n == sum) {
			return true;
		}
		return status;
	}

}
