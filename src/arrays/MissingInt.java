package arrays;

public class MissingInt {

	public static void main(String[] args) {

		int[] n= {1,2,5,7,9,10};
		for(int i=1;i<10;i++) {
			int count=0;
			for(int j=0;j<n.length;j++) {
				if(i==n[j]) {
					count++;
				}
				
			}
			if(count==0) {
			System.out.print(i+" ");
			}
		}
	}

}
