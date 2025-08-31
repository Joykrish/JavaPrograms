package easy.leetcode.java;
import java.util.*;
public class LeetCode179LargestNumber {
	
	
	public static void main(String[] args) {
		int [] nums = {3,30,34,5,9};
		
		System.out.println(largestNumber(nums));
	}


	
	    public static String largestNumber(int[] nums) {
	        // Convert int[] to String[]
	        String[] strNums = new String[nums.length];
	        for(int i = 0; i < nums.length; i++) {
	            strNums[i] = String.valueOf(nums[i]);
	        }

	        // Custom comparator: compare combined strings
	        Arrays.sort(strNums, (a, b) -> (b + a).compareTo(a + b));

	        // If the largest number is '0', then all are '0'
	        if(strNums[0].equals("0")) return "0";

	        // Join all strings
	        StringBuilder result = new StringBuilder();
	        for(String num : strNums) {
	            result.append(num);
	        }

	        return result.toString();
	    }
	}


	
