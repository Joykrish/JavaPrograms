package easy.leetcode.java;

import java.util.Arrays;

public class LeetCode344ReverseString {
	public static void main(String[] args) {
		char[] arr = { 'H', 'a', 'n', 'n', 'a', 'h' };
		reverse(arr);
		
		System.out.println(Arrays.toString(arr));
		
	}

	public static void reverse(char[] arr) {
		char temp = ' ';

		int i = 0;
		int k = arr.length - 1;

		while (i <= k) {
			temp = arr[i];
			arr[i] = arr[k];
			arr[k] = temp;
			i++;
			k--;
		}

	}

}
