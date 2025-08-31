package easy.leetcode.java;

import java.util.HashMap;
import java.util.Map;

public class LeetCode1394LuckyNumber {
	
	public static void main(String[] args) {
		
		int [] arr = {1,2,2,3,3,3};
		System.out.println(findLucky(arr));
	}
	
	    public static int findLucky(int[] arr) {
	        Map<Integer, Integer> freqMap = new HashMap<>();

	        // Count the frequency of each number
	        for (int num : arr) {
	            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
	        }

	        int result = -1;

	        // Find the largest lucky number
	        for (int key : freqMap.keySet()) {
	            if (key == freqMap.get(key)) {
	                result = Math.max(result, key);
	            }
	        }

	        return result;
	    }
	}



