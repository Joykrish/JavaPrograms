package easy.leetcode.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LeetCode2089FindTargetAfterSorting {
	
	public static void main(String[] args) {
		
		int [] nums = {1,2,5,2,3};
		int target = 2;
		
		System.out.println(findTarget(target,nums));
		System.out.println(findTarget2(nums,target));
		
	}
	
	
	public static List<Integer> findTarget(int target,int [] arr){
		List<Integer> lst=new ArrayList<Integer>();
		Arrays.sort(arr);
		
		for(int i=0;i<arr.length;i++) {
		
			if(arr[i]==target) {
				lst.add(i);
			}
		}
		
		return lst;
		
		
	}
	
	
	public static List<Integer> findTarget2(int[] nums, int target) {
	    List<Integer> result = new ArrayList<>();
	    int less = 0, count = 0;

	    for (int num : nums) {
	        if (num < target) less++;
	        else if (num == target) count++;
	    }

	    for (int i = 0; i < count; i++) {
	        result.add(less + i);
	    }

	    return result;
	}


}
