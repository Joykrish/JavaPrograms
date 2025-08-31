package easy.leetcode.java;

import java.util.Stack;

public class LeetCode20ValidPrentheses {

	public static void main(String[] args) {
		String str = "((){[]})";
		System.out.println(isValid(str));

	}

	public static boolean isValid(String str) {

		Stack<Character> st = new Stack<Character>();

		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == '[') {
				st.push(']');
			} else if (str.charAt(i) == '(') {
				st.push(')');
			} else if (str.charAt(i) == '{') { 
				st.push('}');
			}

			else {
				if (st.isEmpty() || str.charAt(i) != st.pop()) {
					return false;
				}
			}
		}
		return st.isEmpty();

	}

}
