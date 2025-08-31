package easy.leetcode.java;

import java.util.Arrays;
public class LeetCode561ArrayPosition {
	
	public static void main(String[] args) {
		int []arr= {6,2,6,5,1,2};
		System.out.println(arrayPairSum(arr));
		
	}


	
	    public static int arrayPairSum(int[] nums) {
	        Arrays.sort(nums);  // Sort the array

	        int sum = 0;
	        for (int i = 0; i < nums.length; i += 2) {
	            sum += nums[i]; // Add every first element in the pair (which is the min)
	        }

	        return sum;
	    }
	}



