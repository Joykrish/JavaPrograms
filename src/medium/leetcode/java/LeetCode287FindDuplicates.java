package medium.leetcode.java;

public class LeetCode287FindDuplicates {
	
	
public static void main(String[] args) {
	
	int [] arr= {3, 1, 3, 4, 2};
	
	System.out.println(findDuplicate(arr));
}
	    public static int findDuplicate(int[] nums) {
	        for (int i = 0; i < nums.length; i++) {
	            int index = Math.abs(nums[i]);

	            if (nums[index] < 0) {
	                return index; // Found the duplicate
	            } else {
	                nums[index] = -nums[index];
	            }
	        }

	        return -1; // Should never reach here
	    }
	}



