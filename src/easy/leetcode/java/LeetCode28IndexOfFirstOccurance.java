package easy.leetcode.java;

public class LeetCode28IndexOfFirstOccurance {
	
	

	    public static int strStr(String haystack, String needle) {
	        int h = haystack.length();
	        int n = needle.length();

	        if (n == 0) return 0; // Edge case: empty needle

	        for (int i = 0; i <= h - n; i++) {
	            if (haystack.substring(i, i + n).equals(needle)) {
	                return i;
	            }
	        }

	        return -1; 
	    }
  
	    public static void main(String[] args) {
	        String haystack = "butsad";
	        String needle = "sad";

	        int index = strStr(haystack, needle);
	        System.out.println("First occurrence: " + index);
	    }
	}



