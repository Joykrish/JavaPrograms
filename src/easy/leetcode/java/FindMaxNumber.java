package easy.leetcode.java;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class FindMaxNumber {
	
public static void main(String[] args) {
	int [] arr= {1,2,4,2,5,3,1,2};
	
	Set<Integer>set=new LinkedHashSet<>();
	
	for(int i=0;i<arr.length;i++) {
		set.add(arr[i]);
	}
	
	List<Integer> ls=new ArrayList<>(set);
	
	Collections.sort(ls);
	
	System.out.println(ls);
		
	}
	
	
}


