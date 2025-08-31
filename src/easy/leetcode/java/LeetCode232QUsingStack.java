package easy.leetcode.java;

import java.util.Stack;

public class LeetCode232QUsingStack {

	Stack<Integer> main;
	Stack<Integer> helper;

	public LeetCode232QUsingStack() {
		main = new Stack<Integer>();
		helper = new Stack<Integer>();
	}

	public void push(int x) {
		while (!main.isEmpty()) {
			helper.push(main.pop());
		}
		main.add(x);

		while (helper.size() > 0) {
			main.push(helper.pop());
		}
	}
	
	public int pop() {
		return main.pop();
	}
	
	public int peek() {
		return main.peek();
	}
	
	public boolean empty() {
		return main.size()==0;
	}

}
