package easy.leetcode.java;

import java.util.Arrays;

public class Leetcode747LNAtleastTwice {
	
	
	public static void main(String[] args) {
		int []nums  = {3,6,1,0};
		
		System.out.println((dominantIndex(nums)));
	}
	
	    public static int dominantIndex(int[] nums) {
	        int max = -1;
	        int index = -1;

	        // Find the largest number and its index
	        for (int i = 0; i < nums.length; i++) {
	            if (nums[i] > max) {
	                max = nums[i];
	                index = i; 
	            }
	        }

	        // Check if it's at least twice every other number
	        for (int i = 0; i < nums.length; i++) {
	            if (i != index && max < 2 * nums[i]) {
	                return -1;
	            }
	        }

	        return index;
	    }
	}



