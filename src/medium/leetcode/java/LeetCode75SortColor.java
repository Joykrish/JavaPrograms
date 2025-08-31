package medium.leetcode.java;

import java.util.Arrays;

public class LeetCode75SortColor {

	public static void main(String[] args) {
		int [] nums = {1,2,3,3,2,1};
		sortColors(nums);
		System.out.println(Arrays.toString(nums));
		
	}

	    public static void sortColors(int[] nums) {  
	        int low = 0, mid = 0, high = nums.length - 1;

	        while (mid <= high) {
	            if (nums[mid] == 0) {
	                // Swap nums[low] and nums[mid], then increment both
	                int temp = nums[low];
	                nums[low] = nums[mid];
	                nums[mid] = temp;
	                low++;
	                mid++;
	            } else if (nums[mid] == 1) {
	                // 1 is already in the correct place
	                mid++;
	            } else {
	                // Swap nums[mid] and nums[high], then decrement high only
	                int temp = nums[mid];
	                nums[mid] = nums[high];
	                nums[high] = temp;
	                high--;
	            }
	        }
	    }
	

}
