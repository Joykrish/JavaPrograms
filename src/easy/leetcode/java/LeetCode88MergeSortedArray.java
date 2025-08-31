package easy.leetcode.java;

import java.util.Arrays;

public class LeetCode88MergeSortedArray {
	
	public static void main(String[] args) {
		
		int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;
        int[] nums2 = {2, 5, 6};
        int n = 3;  

        merge(nums1, m, nums2, n);

        System.out.println("Merged Array: " + Arrays.toString(nums1));
		
	}
	
	
	    public static void merge(int[] nums1, int m, int[] nums2, int n) {
	        int i = m - 1; // Last element in nums1 (valid)
	        int j = n - 1; // Last element in nums2
	        int k = m + n - 1; // Last index of nums1

	        // Merge in reverse order
	        while (i >= 0 && j >= 0) {
	            if (nums1[i] > nums2[j]) {
	                nums1[k--] = nums1[i--];
	            } else {
	                nums1[k--] = nums2[j--];
	            }
	        }   

	        // If nums2 is not finished
	        while (j >= 0) {
	            nums1[k--] = nums2[j--];
	        }
	    }
}


