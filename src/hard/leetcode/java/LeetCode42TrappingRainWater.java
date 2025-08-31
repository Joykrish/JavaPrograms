package hard.leetcode.java;

import java.util.Arrays;

public class LeetCode42TrappingRainWater {

	public static void main(String[] args) {
		int[] arr = { 4,3,0,2,1,5 };
		System.out.println(tappnigWater(arr));

	}

	public static int tappnigWater(int[] height) {
		int n = height.length;
		int[] leftMax = new int[n];
		int[] rightMax = new int[n];
		leftMax[0] = height[0];
		for (int i = 1; i < height.length; i++) {

			leftMax[i] = Math.max(height[i], leftMax[i - 1]);
		}

		rightMax[n - 1] = height[n - 1];
		for (int i = n - 2; i >= 0; i--) {
			rightMax[i] = Math.max(height[i], rightMax[i + 1]);
		}

		int sum = 0;
		
		System.out.println(Arrays.toString(leftMax));
		System.out.println(Arrays.toString(rightMax));

		for (int i = 0; i < n; i++) {
			sum = sum + (Math.min(rightMax[i],leftMax[i])- height[i]);
		}
		return sum;
	}

}
