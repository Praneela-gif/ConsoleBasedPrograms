package practice;

public class PalindromeString {
//	Reverse a string / check palindrome
//	Given a string, reverse it. Or check if it is a palindrome.

	public static void main(String[] args) {

		String s="Malayalam";
		String res="";
		
		for(int i=s.length()-1;i>=0;i--) {
			res+=s.charAt(i);
		}
		if(s.equalsIgnoreCase(res)) {
			System.out.println("palindrome");
		}else {
			System.out.println("not palindrome");
		}
	}

}
