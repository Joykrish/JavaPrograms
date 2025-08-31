package medium.leetcode.java;

import java.util.Arrays;

public class LeetCode238ProductExceptSelf {
	
	public static void main(String[] args) {
		
		int [] arr= {1,2,3,4};
		System.out.println(Arrays.toString(ProductExceptSelf(arr)));
	}
	
	public static int [] ProductExceptSelf(int [] arr) {
		int n=arr.length;
		int [] output=new int[n];
		
		output[0]=1;
		
		for(int i=1;i<arr.length;i++) {
			output[i]=arr[i-1]*output[i-1];
		}
		
		int initialPrefix=1;
		for(int i=n-1;i>=0;i--) {
			output[i]=initialPrefix*output[i];
			initialPrefix=initialPrefix*arr[i];
		}
		
		return output;	
	}
	
	

}
