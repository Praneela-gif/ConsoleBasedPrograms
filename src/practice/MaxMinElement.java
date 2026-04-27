package practice;

public class MaxMinElement {

	public static void main(String[] args) {

//		Find smallest and largest element in an array
//		Given an int array, find the minimum and the maximum.
		
		int[] n= {1,5,8,9,3,2};
		int min=n[0];
		int max=n[0];
		
		for(int i=0;i<n.length;i++) {
			if(n[i]>max) {
				max=n[i];
			}
			if(n[i]<min) {
				min=n[i];
			}
		}
		System.out.println(min+" ");
		System.out.println(max+" ");
	}

}
