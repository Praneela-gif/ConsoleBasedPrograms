package arrays;

public class SecondLargest {

	public static void main(String[] args) {

		int[] arr= {100,10,39,58,60,28,49,90,80};
		int max=Integer.MIN_VALUE;
//		int secmax=Integer.MIN_VALUE;
		
//		int max=arr[0];
		int secmax=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				secmax=max;
				max=arr[i];
			}
			
		
		if(arr[i]>secmax && arr[i]!=max) {
			secmax=arr[i];
		}
		}
		System.out.println(secmax+" ");
	}

}
