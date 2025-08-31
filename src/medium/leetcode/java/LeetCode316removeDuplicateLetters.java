package medium.leetcode.java;

import java.util.Stack;

public class LeetCode316removeDuplicateLetters {
	
	
	public static void main(String[] args) {
		String s = "bcabc";
		System.out.println(removeDuplicateLetters(s));
	}
	
	

	    public static String removeDuplicateLetters(String s) {
	        int[] lastIndex = new int[26]; // Last occurrence of each char
	        boolean[] visited = new boolean[26]; // Track if char is in stack

	        for (int i = 0; i < s.length(); i++) {
	            lastIndex[s.charAt(i) - 'a'] = i;
	        }

	        Stack<Character> stack = new Stack<>();

	        for (int i = 0; i < s.length(); i++) {
	            char c = s.charAt(i);

	            // Skip if already in result
	            if (visited[c - 'a']) 
	            	continue;

	            // Remove chars that are bigger and appear later again
	            while (!stack.isEmpty() && c < stack.peek() && lastIndex[stack.peek() - 'a'] > i) {
	                visited[stack.pop() - 'a'] = false;
	            }

	            stack.push(c);
	            visited[c - 'a'] = true;
	        }

	        // Build result from stack
	        StringBuilder result = new StringBuilder();
	        for (char c : stack) {
	            result.append(c);
	        }

	        return result.toString();
	    }
	}



