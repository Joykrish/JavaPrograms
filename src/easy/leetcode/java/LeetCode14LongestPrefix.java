package easy.leetcode.java;

public class LeetCode14LongestPrefix {
	
	
	    public static void main(String[] args) {
	        String[] strs = {"flower", "flow", "flight"};
	        System.out.println("Longest Common Prefix: " + longestCommonPrefix(strs)); // Output: fl
	    }

	    public static String longestCommonPrefix(String[] strs) {
	        if (strs == null || strs.length == 0) return "";

	        // Start with the first string as prefix
	        String prefix = strs[0];

	        for (int i = 1; i < strs.length; i++) {
	            // Reduce the prefix until it matches the beginning of the current string
	            while (strs[i].indexOf(prefix) != 0) {
	                prefix = prefix.substring(0, prefix.length() - 1);
	                if (prefix.isEmpty()) return "";
	            }
	        }

	        return prefix;
	    }
	}


 
