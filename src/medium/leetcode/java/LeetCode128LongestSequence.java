package medium.leetcode.java;

import java.util.HashMap;
import java.util.Map;

public class LeetCode128LongestSequence {

	public static void main(String[] args) {
		int[] nums = { 100,4,200,1,3,2 };

		System.out.println(getLongestSequence(nums));
	}

	public static int getLongestSequence(int[] arr) {
		Map<Integer, Boolean> map = new HashMap<>();

		for (int i = 0; i < arr.length; i++) {
			map.put(arr[i], false);

		}
		for (int i : map.keySet()) {
			if (!map.containsKey(i - 1)) {
				map.put(i, true);
			}

		}
		System.out.println(map);
		  
		
		int max=0;

		for(int key:map.keySet()) {
			int k=1;
			if(map.get(key)==true) {
				while(map.containsKey(key+k)==true){
					k++;
				}
			}
			max=Math.max(max, k);
		}
		return max;
	}

}
