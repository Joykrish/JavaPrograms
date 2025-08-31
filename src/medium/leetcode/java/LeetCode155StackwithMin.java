package medium.leetcode.java;

import java.util.Stack;

public class LeetCode155StackwithMin {

	Stack<Integer> mainStack;
	Stack<Integer> minStack;

	public LeetCode155StackwithMin() {
		mainStack = new Stack<>();
		minStack = new Stack<>();
	}

	
	public static void main(String[] args) {
		LeetCode155StackwithMin obj=new LeetCode155StackwithMin();
		obj.push(10);
		obj.push(9);
		obj.push(11);
		obj.push(8);
		obj.push(7);
		obj.push(3);
		
		System.out.println("Top value is: "+obj.top());
		System.out.println("Minimum value is: "+obj.getMin());
		
	}
	public void push(int val) {
		mainStack.push(val);
		// Push the new minimum
		if (minStack.isEmpty() || val <= minStack.peek()) {
			minStack.push(val);
		}
	}

	public void pop() {
		int removed = mainStack.pop();
		if (removed == minStack.peek()) {
			minStack.pop(); // remove from minStack only if it was the min
		}
	}

	public int top() {
		return mainStack.peek();
	}

	public int getMin() {
		return minStack.peek(); // current minimum
	}
}
