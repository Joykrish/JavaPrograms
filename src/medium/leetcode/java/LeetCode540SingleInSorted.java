package medium.leetcode.java;

public class LeetCode540SingleInSorted {
	
	public static void main(String[] args) {
	 int []nums = {1,2,2,3,3,4,4,5,5};
	 System.out.println(singleNonDuplicate(nums));
	}
	
	    public static int singleNonDuplicate(int[] nums) {
 	        int left = 0;
	        int right = nums.length - 1;

	        while (left < right) {
	            int mid = left + (right - left) / 2;

	            if (mid % 2 == 0) {
	                if (nums[mid] == nums[mid + 1]) {
	                    left = mid + 2;
	                } else {  
	                    right = mid;
	                }
	            } else {
	                if (nums[mid] == nums[mid - 1]) {
	                    left = mid + 1;
	                } else {
	                    right = mid - 1;
	                }
	            }
	        }

	        return nums[left];
	    }
	


}
