package practice;

public class RemoveDuplicates {
//	Remove duplicates from array or list
//	Given an array, remove duplicates (you can use Java collections, or do it manually).

	public static void main(String[] args) {

		String str="programming";
		String res="";
		for(int i=0;i<str.length();i++) {
//			char c=str.charAt(i);
		
		if(res.indexOf(str.charAt(i))==-1) {
			res+=str.charAt(i);
//			res+=c;
		}
		}
		System.out.print(res+" ");
	}

}
