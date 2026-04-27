package arrays;

public class MissingInt1 {

	public static void main(String[] args) {

		int[] n= {1,2,4,5,7};
		int length=n.length;
		for(int i=1;i<=length+1;i++) {
			int count=0;
			for(int j=0;j<length;j++) {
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
