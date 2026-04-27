package practice;

import java.util.Scanner;

public class LeapYearEx {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int year = sc.nextInt();

		if ((year % 400 == 0) || (year % 4 == 0) && (year % 100 != 0)) {
			System.out.println("given number is leap year");
		} else {
			System.out.println("given number is not aleap year");

		}
	}
}
