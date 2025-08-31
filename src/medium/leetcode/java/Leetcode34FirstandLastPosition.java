package medium.leetcode.java;

import java.util.Arrays;

public class Leetcode34FirstandLastPosition {
	
	
	
	public static void main(String[] args) {
		
		int [] nums = {5,7,7,8,8,10};
		int target = 8;
		System.out.println(Arrays.toString(searchRange(nums,target)));
	}
	
	    public static int[] searchRange(int[] nums, int target) {
	        int first = findFirst(nums, target);
	        int last = findLast(nums, target);
	        return new int[]{first, last};
	    }

	    private static int findFirst(int[] nums, int target) {
	        int index = -1;
	        int left = 0, right = nums.length - 1;

	        while (left <= right) {
	            int mid = left + (right - left) / 2;
	            if (nums[mid] == target) {
	                index = mid;
	                right = mid - 1; // keep searching on the left
	            } else if (nums[mid] < target) {
	                left = mid + 1;
	            } else {
	                right = mid - 1;
	            }
	        }

	        return index;
	    }

	    private static int findLast(int[] nums, int target) {
	        int index = -1;
	        int left = 0, right = nums.length - 1;

	        while (left <= right) {
	            int mid = left + (right - left) / 2;
	            if (nums[mid] == target) {
	                index = mid;
	                left = mid + 1; // keep searching on the right
	            } else if (nums[mid] < target) {
	                left = mid + 1;
	            } else {
	                right = mid - 1;
	            }
	        }

	        return index;
	    }
	}



