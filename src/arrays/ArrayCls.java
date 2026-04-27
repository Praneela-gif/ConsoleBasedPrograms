package arrays;

import java.util.Arrays;

public class ArrayCls {

	public static void main(String[] args) {

//		 public class ArrayEx5 { 
//			 public static void main(String[] args) { 
//			 int arr[] = {1,2,3,4,5}; 
//			 for(int i=arr.length-1;i>=0;i--){ 
//			 System.out.print(arr[i] + " "); 
//			 } 
//			 } 
//			 } 
//			 2. public class ArrayEx6 { 
//			 public static void main(String[] args) { 
//			 int arr[] = {1,2,3,4,5,6}; 
//			 int count = 0; 
//			 for(int num : arr){ 
//			 if(num % 2 == 0){ 
//			 count++; 
//			 } 
//			 } 
//			 System.out.println(count); 
//			 } 
//			 } 
//			 3.public class ArrayExample8 { 
//			 public static void main(String[] args) { 
//			 int arr1[] = {10,20,30}; 
//			 int arr2[] = new int[arr1.length]; 
//			 for(int i=0;i<arr1.length;i++){ 
//			 arr2[i] = arr1[i]; 
//			 } 
//			 for(int num : arr2){ 
//			 System.out.print(num + " "); 
//			 } 
//			 } 
//			 } 
//			 4. import java.util.Arrays; 
//			 public class ArrayExample10 { 
//			 public static void main(String[] args) { 
//			 int arr[] = {5,2,9,1,3}; 
//
//			 Arrays.sort(arr); 
//			 for(int num : arr){ 
//			 System.out.print(num + " "); 
//			 } 
//			 } 
//			 } 
//			 5. public class ArrayExample11 { 
//			 public static void main(String[] args) { 
			 int arr[] = {10,20,30,40}; 
			 int sum = 0; 
			 for(int i=0;i<arr.length;i++){ 
			 sum += arr[i]; 
			 } 
			 double avg = sum / arr.length; 
			 System.out.println("Average = " + avg); 
			 } 
			 }
//	}
//
//}
