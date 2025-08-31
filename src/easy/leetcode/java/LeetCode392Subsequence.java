package easy.leetcode.java;

public class LeetCode392Subsequence {
	
	
	public static void main(String[] args) {
		String s = "abc";
		String t = "ahbgdc";
		
		System.out.println(isSubsequence(s,t));
	}
	
	
	    public static boolean isSubsequence(String s, String t) {
	        int i = 0, j = 0;   

	        while (i < s.length() && j < t.length()) {
	            if (s.charAt(i) == t.charAt(j)) {
	                i++;  // move pointer on s
	            }
	            j++;  // always move pointer on t
	        }

	        return i == s.length();  // if all chars in s were matched
	    }
	}



