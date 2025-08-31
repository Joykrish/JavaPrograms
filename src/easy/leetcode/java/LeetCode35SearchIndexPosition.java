package easy.leetcode.java;

public class LeetCode35SearchIndexPosition {
	

	    public static int searchInsert(int[] nums, int target) {
	        int left = 0;
	        int right = nums.length - 1;

	        while (left <= right) {
	            int mid = left + (right - left ) / 2;

	            if (nums[mid] == target)
	                return mid;
	            else if (nums[mid] < target)
	                left = mid + 1;
	            else
	                right = mid - 1;
	        }

	        // target not found, return insertion position
	        return left;
	    }

	    public static void main(String[] args) {
	        int[] nums = {1, 3, 5, 6, 8, 10, 12, 15, 18, 21, 24, 27};
	        int target = 20;

	        int index = searchInsert(nums, target);
	        System.out.println("Insert position: " + index);  // Output: 2
	    }
	}


