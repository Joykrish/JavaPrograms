package easy.leetcode.java;

public class LeetCode724PivotIndex {

	public static void main(String[] args) {
		int [] nums = {1,7,3,6,5,6};
		System.out.println(findPivotIndex(nums));
	}

	public static int findPivotIndex(int[] arr) {

		int leftSum = 0;
		int rightSum = 0;

		for (int a : arr) {
			rightSum += a;

		}

		for (int i = 0; i < arr.length; i++) {
			leftSum += arr[i];
			if (leftSum == rightSum) {
				return i;
			}
			rightSum -= arr[i];
		}

		return -1;
	}
}