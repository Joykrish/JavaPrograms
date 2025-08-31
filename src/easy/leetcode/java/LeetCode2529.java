package easy.leetcode.java;

public class LeetCode2529 {
	public static void main(String[] args) {
		int [] arr = {-2,-1,-1,1,2,3};
		System.out.println(maximumCount(arr));
	}
	
	    public static int maximumCount(int[] nums) {
	        int n = nums.length;
	        
	        // Find the index of first positive number using binary search
	        int posIndex = findFirstGreaterThanZero(nums);

	        // Find the index of first zero (if any), to calculate negative count
	        int negIndex = findFirstGreaterOrEqualZero(nums);

	        int positives = n - posIndex;
	        int negatives = negIndex;

	        return Math.max(positives, negatives);  
	    }

	    // Find first index where number > 0
	    private static int findFirstGreaterThanZero(int[] nums) {
	        int low = 0, high = nums.length;
	        while (low < high) {
	            int mid = low + (high - low) / 2;
	            if (nums[mid] <= 0) {
	                low = mid + 1;
	            } else {
	                high = mid;
	            }
	        }
	        return low;
	    }

	    // Find first index where number >= 0
	    private static int findFirstGreaterOrEqualZero(int[] nums) {
	        int low = 0, high = nums.length;
	        while (low < high) {
	            int mid = low + (high - low) / 2;
	            if (nums[mid] < 0) {
	                low = mid + 1;
	            } else {
	                high = mid;
	            }
	        }
	        return low;
	    }
	}



