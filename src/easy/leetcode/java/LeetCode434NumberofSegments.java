package easy.leetcode.java;

public class LeetCode434NumberofSegments {
	
	public static void main(String[] args) {
		
	String	 s = "Hello, my name is John";

		
		System.out.println(countSegments(s));
		
	}
	
	
	    public static int countSegments(String s) {
	        if (s == null || s.trim().isEmpty()) return 0;

	        String[] segments = s.trim().split("\\s+");
	        return segments.length;
	    }
	}



