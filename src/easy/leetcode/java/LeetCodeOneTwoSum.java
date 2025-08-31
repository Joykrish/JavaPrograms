package easy.leetcode.java;
import java.util.HashMap;
import java.util.Map;

public class LeetCodeOneTwoSum {
	
		    public static void main(String[] args) {
	        int[] nums = {2, 7, 11, 15};
	        int target = 17;

	        int[] result = twoSum(nums, target);
	        System.out.println("Output: [" + result[0] + ", " + result[1] + "]");
	    }

	    public static int[] twoSum(int[] nums, int target) {
	        Map<Integer, Integer> map = new HashMap<>();

	        for (int i = 0; i < nums.length; i++) {
	            int complement = target - nums[i];

	            if (map.containsKey(complement)) {
	                return new int[] { map.get(complement), i };
	            }

	            map.put(nums[i], i);
	        }

	        // If no solution is found (should not happen per problem statement)
	        return new int[] {};
	    }
	}



