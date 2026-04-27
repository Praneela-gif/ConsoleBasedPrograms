package Patterns;

public class ZeroOnesPattern {

	public static void main(String[] args) {

		for(int i=0;i<4;i++) {
			if(i%2==0) {
				for(int j=0;j<5;j++) {
				if((i+j)%2==0) {
					System.out.print("1");
				}else {
					System.out.print("0");
				}
				
				}
			}else if(i%2==1) {
				for(int j=0;j<5;j++) {
					if((i+j)%2==0) {
						System.out.print("1");
					}else {
						System.out.print("0");
					}
					
					}
			}
			System.out.println();
		}
	}

}
