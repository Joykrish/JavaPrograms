package easy.leetcode.java;

public class LeetCode1464MaximumProductofTwoElementsinanArray {
	
	public static void main(String[] args) {
		
		  int [] nums = {3, 4, 5, 2};
		System.out.println(maxProduct(nums));
	}
	
	
	
	
	    public static int maxProduct(int[] nums) {
	        int firstMax = 0;
	        int secondMax = 0;

  	        for (int num : nums) {
	            if (num > firstMax) {
	                secondMax = firstMax;
	                firstMax = num;
	            } else if (num > secondMax) {
	                secondMax = num; 
	            }
	        }

	        return (firstMax - 1) * (secondMax - 1);
	    }
	}



