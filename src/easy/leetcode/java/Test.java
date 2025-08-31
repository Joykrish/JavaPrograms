package easy.leetcode.java;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class Test {

	public static void main(String[] args) {
		int[] arr = { 100, 4, 200, 1, 3, 2, 201, 202, 203, 204, 205 };
		waitofLastStone(arr);

	}

	public static void waitofLastStone(int[] arr) {

		Arrays.sort(arr);

		int currentCount = 1;
		int maxCount = 1;
		int start = 0;
		int maxStart = 0;

		for (int i = 1; i < arr.length; i++) {
			if (arr[i] == arr[i - 1]) {
				continue;
			} else if (arr[i] == arr[i - 1] + 1) {
			currentCount++;
			}
			else {
				if(currentCount>maxCount) {
					maxCount=currentCount;
					
					
				}
				start=i;
				
				currentCount=1;
				maxStart=start;
			}

		}
		
		if(currentCount>maxCount) {
			maxCount=currentCount;
			
		}
		
		System.out.println(Arrays.toString(Arrays.copyOfRange(arr, maxStart, maxStart+maxCount)));

	}

}
