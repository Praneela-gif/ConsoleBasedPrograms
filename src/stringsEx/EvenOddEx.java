package stringsEx;

public class EvenOddEx {

	public static void main(String[] args) {

		int n=12345;
		int pos=1;
		int rem=0;
		int product=1;
		int sum=0;
		
		while(n>0) {
		rem=n%10;
		
		
		if(pos%2==1) {
		product=product*rem;
		}else  {
		sum=sum+rem;
		}
		n=n/10;
		pos++;
		
	}
		System.out.print(product+"Product");
		System.out.print(sum+"Sum ");
		int difference=product-sum;
		System.out.println(difference);
		}
		
		
	}


