package medium.leetcode.java;

public class LeetCode162FindPeakElement {
	public static void main(String[] args) {
		int[] nums = {1,2,1,3,5,6,4};
		
		System.out.println(findPeakElement(nums));
	}
	
	
	
	    public static int findPeakElement(int[] nums) {
	        int left = 0;
	        int right = nums.length - 1;

	        while (left < right) {
	            int mid = left + (right - left) / 2;

	            if (nums[mid] > nums[mid + 1]) {
	                // Peak is on the left side (including mid)
	                right = mid;
	            } else {
	                // Peak is on the right side
	                left = mid + 1;
	            }
	        }

	        return left; // or right (both point to a peak)
	    }
	

}
