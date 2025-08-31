package easy.leetcode.java;

import java.util.Arrays;

public class LeetCode66PlusOne {

	public static void main(String[] args) {
		int[] arr = { 9 };
		
		System.out.println(Arrays.toString(PlusOne(arr)));

	}

	public static int[] PlusOne(int[] arr) {

		for (int i = arr.length - 1; i >= 0; i--) {
			
			if(arr[i]<9) {
				arr[i]=arr[i]+1;
				return arr;
				
			}
			arr[i]=0;
		}
			
			int [] result=new int [arr.length+1];
			result[0]=1;
			
			return result;
			
			}
			
		
		
		
	}


