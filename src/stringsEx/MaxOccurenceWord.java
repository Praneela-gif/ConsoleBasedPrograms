package stringsEx;

public class MaxOccurenceWord {

	public static void main(String[] args) {

		String str="java is simple and it is platform independent";
		String[] s=str.split(" ");
		String res="";
		
		int maxCount=0;
		for(int i=0;i<s.length;i++) {
			int count=1;
			for(int j=i+1;j<s.length;j++) {
				if(s[i].equals(s[j])) {
					count++;
				}
			}
			if(count>maxCount) {
				maxCount=count;
				res=s[i];
			}
		}
		System.out.println("Max Occurence :"+res);
		System.out.println("count:"+maxCount);
	}

}
