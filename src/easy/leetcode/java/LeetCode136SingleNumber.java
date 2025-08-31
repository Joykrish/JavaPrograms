package easy.leetcode.java;

import java.util.HashSet;
import java.util.Set;

public class LeetCode136SingleNumber {
public static void main(String[] args) {
	int [] arr= {2,2,1};
	System.out.println(findSingleNumber(arr));
}

public static int findSingleNumber(int [] arr) {

	Set<Integer> set=new HashSet<>();
	
	for(int i:arr) {
		if(set.contains(i)) {
			set.remove(i);
		}
		else {
			set.add(i);
		}
	}
	return set.iterator().next();
}
}
