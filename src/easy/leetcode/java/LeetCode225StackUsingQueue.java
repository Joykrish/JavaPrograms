package easy.leetcode.java;

import java.util.LinkedList;
import java.util.Queue;

public class LeetCode225StackUsingQueue {
	
	private Queue<Integer> main;
	private Queue<Integer> helper;
	
	
	
	LeetCode225StackUsingQueue(){
		main=new LinkedList<>();
		helper=new LinkedList<>();
	}
	
	 public void push(int x) {
	 
		 while(main.size()>0) {
			 helper.add(main.remove());
		 }
	 
	 main.add(x);
	 while(helper.isEmpty()) {
		 main.add(helper.remove());
	 }
	 
	 }
	 
	 
	 public int pop() {
		 return main.remove();
	        
	    }
	    
	    public int top() {
	    	return main.peek();
	        
	    }
	    
	    public boolean empty() {
	    	if (main.size()>0) {
	    		return false;
	    	}
	    	return true;
	        
	    }
	 
	 

}
 