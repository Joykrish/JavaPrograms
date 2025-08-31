package medium.leetcode.java;

import java.util.Stack;

public class LeetCode921AddValidParenthesis {
	
	
	public static void main(String[] args) {
		
		System.out.println(minimumParenthesisAdd("))"));
		
	}
	
	public static int minimumParenthesisAdd(String s) {
		
		Stack<Character> st=new Stack<>();
		char  arr[]=s.toCharArray();
		int count=0;
		for(int i=0;i<arr.length;i++) {
			char c=s.charAt(i);
			
			if(c=='(') {
				st.push(c);
			}else if(st.size()>0 && st.peek()=='(') {
				st.pop();
			}else {
				count++;
			}
		}
		return count+st.size();
		
		
	}

}
