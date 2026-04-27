package practice;

import java.util.Scanner;

public class CheckEmail {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Email :");
		String mail = sc.nextLine();
		
		String regex="[A-Za-z0-9+.-_]+@[A-Za-z0-9+.-]+$";
		if(mail.matches(regex)) {
			System.out.println("valid mail");
		}else {
			System.out.println("invalid mail");
		}

	}

}
