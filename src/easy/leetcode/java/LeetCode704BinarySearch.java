package easy.leetcode.java;

import java.util.Arrays;

public class LeetCode704BinarySearch {
	
	public static void main(String[] args) {
		
		
		int [] arr={-1,0,3,5,9,12};
		int target=124;
		System.out.println(binarySearch(arr,target));
	}
	
	public static int binarySearch(int [] arr,int target) {
		
		Arrays.sort(arr);
		
		int left=0;
		int right=arr.length-1;
		
		while(left<=right) {
			int mid=(left+right)/2;
			
			if(arr[mid]==target) return mid;
			
			if(target>arr[mid]) {
				left=mid+1;
				//left++;
			}
			else {
				right=mid-1;
				//right--;
			}
		}
		return -1;
		
	}

}
