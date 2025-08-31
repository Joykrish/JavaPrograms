package easy.leetcode.java;

import java.util.ArrayList;
import java.util.List;

public class LeetCode448DisappearedNumber {
public static void main(String[] args) {
	
	int[] nums = {4,3,2,7,8,2,3,1};
	System.out.println(findDisappearedNumbers(nums));
}


    public static List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> result = new ArrayList<>();

        // Step 1: Mark seen elements as negative
        for (int i = 0; i < nums.length; i++) {
            int index = Math.abs(nums[i]) - 1; // Convert to index
            if (nums[index] > 0) {
                nums[index] = -nums[index]; // Mark as seen
            }
        }

        // Step 2: Find indices that are still positive (not visited)
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                result.add(i + 1); // This index+1 was missing
            }
        }

        return result;
    }
}


