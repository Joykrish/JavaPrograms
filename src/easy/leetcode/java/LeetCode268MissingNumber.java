package easy.leetcode.java;

public class LeetCode268MissingNumber {
	
	public static void main(String[] args) {
		
		int [] nums = {9,6,4,2,3,5,7,0,1};
		System.out.println(missingNumber(nums));
		System.out.println(bruiteForce(nums));
	}
	
	    public static int missingNumber(int[] nums) {
	        int n = nums.length;
	        int expectedSum = n * (n + 1) / 2;
	        
	        int actualSum = 0;
	        for (int num : nums) {
	            actualSum += num;
	        }

	        return expectedSum - actualSum;
	    }
	    
	    
	    public static int bruiteForce(int[] nums) {
	    	
	    	
	    	
	    	int n=nums.length;
	    	
	    	for(int i=0;i<=n;i++) {
	    		boolean isfound=false;
	    		for(int num:nums) {
	    			if(num==i) {
	    				isfound=true;
	    				break;
	    			}
	    		}
	    		if(!isfound) {
	    			return i;
	    			}
	    	}
	    	return -1;
	    }
	}



