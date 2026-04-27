package practice;

public class LongestPalindrome {

	
		
		    static String longest(String s) {
		        String res = "";
		        for (int i = 0; i < s.length(); i++) {
		            for (int j = i; j < s.length(); j++) {
		                String sub = s.substring(i, j + 1);
		                if (isPal(sub) && sub.length() > res.length())
		                    res = sub;
		            }
		        }
		        return res;
		    }

		    // Check palindrome manually without StringBuilder
		    static boolean isPal(String s) {
		        int left = 0;
		        int right = s.length() - 1;

		        while (left < right) {
		            if (s.charAt(left) != s.charAt(right))
		                return false;
		            left++;
		            right--;
		        }
		        return true;
		    }

		    public static void main(String[] args) {
		        System.out.println(longest("malamam"));
		    }
		}

	


