package easy.leetcode.java;

import java.util.Arrays;

public class LeetCode283 {
	
	public static void main(String[] args) {
		
		 int [] nums= {0,1,0,3,12};
		 System.out.println(Arrays.toString(moveZeros(nums)));
		
	}
	
	
	public static int [] moveZeros(int [] nums) {
		 int insertPos = 0;

	        // Step 1: Move non-zero elements forward
	        for (int num : nums) {
	            if (num != 0) {
	                nums[insertPos++] = num;
	            }
	        }

	        // Step 2: Fill the rest with zeros
	        while (insertPos < nums.length) {
	            nums[insertPos++] = 0;
	        }
	        return nums;

}
}
