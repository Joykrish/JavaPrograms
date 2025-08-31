package easy.leetcode.java;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LeetCode349ArrayIntersection {
public static void main(String[] args) {
	int [] nums1 = {4,9,5};
	int [] nums2 = {9,4,9,8,4};
	System.out.println(Arrays.toString(intersection(nums1,nums2)));
	
}

public static int[] intersection(int [] arr1,int[] arr2) {
	Set<Integer> set=new HashSet<>();
	for(int i:arr1) {
		set.add(i);
	}
	Set<Integer> intersection=new HashSet<>();
	for(int j:arr2) {
		if(set.contains(j)) {
			intersection.add(j);	
		}
	}
	
	int [] result=new int[intersection.size()];
	int  x=0;
	for(int k:intersection) {
		result[x]=k;
		x++;
		
	}
	return result;
	
}
}
