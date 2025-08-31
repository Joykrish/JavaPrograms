package easy.leetcode.java;

import java.util.*;

public class LeetCode228SumaryRanges {
public static void main(String[] args) {
	
	int [] arr= {0,1,2,4,5,7};
 	System.out.println(summaryRanges(arr));
}
	public static List<String> summaryRanges(int[] nums) {
		List<String> result = new ArrayList<>();

		if (nums == null || nums.length == 0) 
			return result;

		int start = nums[0];
   
		for (int i = 1; i <= nums.length; i++) {
			// If it's the end or not consecutive
			if (i == nums.length || nums[i] != nums[i - 1] + 1) {
				if (start == nums[i - 1]) {
					result.add(String.valueOf(start));
				} else {
					result.add(start + "->" + nums[i - 1]);
				}

				// Reset start for the next range
				if (i < nums.length) {
					start = nums[i];
				}
			}
		}

		return result;
	}
}
