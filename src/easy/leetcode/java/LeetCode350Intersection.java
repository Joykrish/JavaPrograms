package easy.leetcode.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LeetCode350Intersection {
	public static void main(String[] args) {

		int[] nums1 = { 4, 9, 5 };
		int[] nums2 = { 9, 4, 9, 8, 4 };
		System.out.println(Arrays.toString(intersectionArray(nums1, nums2)));

	}

	public static int[] intersectionArray(int[] arr1, int[] arr2) {

		Map<Integer, Integer> map = new HashMap<>();
		List<Integer> result = new ArrayList<>();

		// Count frequencies of elements in nums1
		for (int num : arr1) {
			map.put(num, map.getOrDefault(num, 0) + 1);
		}

		// For each element in nums2, check if it is present in map
		for (int num : arr2) {
			if (map.containsKey(num) && map.get(num) > 0) {
				result.add(num);
				map.put(num, map.get(num) - 1); // Decrease count
			}
		}

		// Convert result list to array
		int[] intersection = new int[result.size()];
		for (int i = 0; i < result.size(); i++) {
			intersection[i] = result.get(i);
		}

		return intersection;
	}
}
