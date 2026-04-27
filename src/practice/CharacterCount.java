package practice;

public class CharacterCount {
//	Count occurrences of characters or words in a string
//	Given a string, count how many times each character appears.

	public static void main(String[] args) {

		String s="abbccc";
		String s1="";
		
		for(int i=0;i<s.length();i++) {
			int count=0;
			String s2=""+s.charAt(i);
			if(s1.contains(s2)) {
				continue;
			}
			for(int j=i;j<s.length();j++) {
			if(s.charAt(i)==s.charAt(j)) {
				count++;
				s1+=s.charAt(i);
			}
			}
			System.out.println(s.charAt(i)+":"+count);

		}
	}

}
