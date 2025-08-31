package easy.leetcode.java;

public class LeetCode27RemoveElement {
	
	    public static int removeElement(int[] nums, int val) {
	        int i = 0; // pointer for storing valid elements

 	        for (int j = 0; j < nums.length; j++) {
	            if (nums[j] != val) {
	                nums[i] = nums[j];
	                i++;
	            }
	        }

	        return i; // length of array after removing elements
	    }

	    public static void main(String[] args) {
	        int[] nums = {3, 2, 2, 3};
	        int val = 3;

	        int newLength = removeElement(nums, val);

	        System.out.println("New length: " + newLength);
	        System.out.print("Modified array: ");
	        for (int i = 0; i < newLength; i++) {
	            System.out.print(nums[i] + " ");
	        }
	    }
	}



