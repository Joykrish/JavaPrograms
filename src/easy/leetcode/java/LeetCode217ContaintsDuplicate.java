package easy.leetcode.java;

import java.util.HashSet;

public class LeetCode217ContaintsDuplicate {
	
	public static void main(String[] args) {
		
		 int [] nums = {1,1,1,3,3,4,3,2,4,2};
		 
		 System.out.println(containsDuplicate(nums));
	}
	
	public static boolean containsDuplicate(int [] arr) {
		
		HashSet<Integer> st=new HashSet<Integer>();
		
		for(int i:arr) {
			if (!st.add(i)) {
				return true;
			}
		}
		return false;
		
	}

}
