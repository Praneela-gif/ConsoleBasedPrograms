package arrays;

import java.util.Scanner;

public class MagicNumberEx {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number :");//64
		int n=sc.nextInt();
		
//		int temp=n;
		int rem=0;
		int res=0;
		int sum = n;

        // Keep summing digits until a single digit
        while (sum > 9) {
            int temp = sum;
            sum = 0;
            while (temp > 0) {
                sum += temp % 10;
                temp /= 10;
            }
        }
//		while(temp>0) {
//			rem=temp%10;
//			res+=rem;
//			temp=temp/10;
//		}
//		int res1=0;
//		while(res>0) {
//			rem=res%10;
//			res1+=rem;
//			res=res/10;
//		}
		if(sum==1) {
			System.out.println("given number is magic number");
		}else {
			System.out.println("given number is not magic number");
		}
	}

}
