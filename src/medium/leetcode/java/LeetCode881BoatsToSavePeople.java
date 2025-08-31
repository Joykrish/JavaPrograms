package medium.leetcode.java;

import java.util.Arrays;

public class LeetCode881BoatsToSavePeople {
	
	public static void main(String[] args) {
		int [] people= {3,5,3,4};
		System.out.println(findPeopleToSave(people,5));
		
		
	}
	
	public static int findPeopleToSave(int [] arr,int limit) {
		Arrays.sort(arr);
		
		int start=0;
		int end=arr.length-1;
		
		int count=0;
		
		while(start<=end) {
			if(arr[start]+arr[end]<=limit) {
				start++;
				end--;
			}
			else {
				end--;
			}
			count++;
		}
		return count;
	}

}
