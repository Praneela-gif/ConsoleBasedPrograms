package stringsEx;

public class AppendChar {

	public static void main(String[] args) {

		String s="pranela";
//		StringBuilder sb=new StringBuilder(s);
//		sb.insert(5, 'e');
//		System.out.println(sb);
		
		int index=5;
		char c='e';
		String s1=s.substring(0, index)+c+s.substring(index);
		System.out.println(s1);
		
	}

}
