package medium.leetcode.java;

public class Leetcode53MaximumSubarray {
	
	
	public static void main(String[] args) {
		int arr[]= {-2,1,-3,4,-1,2,1,-5,4};
		System.out.println(maxSubArray(arr));
	}
	    public static int maxSubArray(int[] nums) {
	        int maxSoFar = nums[0]; // Maximum sum so far
	        int currentMax = nums[0]; // Current subarray sum

	        for (int i = 1; i < nums.length; i++) {
	            // Either extend the current subarray or start a new one from current element
	            currentMax = Math.max(nums[i], currentMax + nums[i]);
	            System.out.println("CurrentMax is :"+currentMax);
	            maxSoFar = Math.max(maxSoFar, currentMax);
	            System.out.println("Max so far  is :"+maxSoFar);
	        }

	        return maxSoFar;
	    }
	}
 


