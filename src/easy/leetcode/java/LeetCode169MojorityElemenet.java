package easy.leetcode.java;

import java.util.HashMap;
import java.util.Map;

public class LeetCode169MojorityElemenet {
	
	
public static void main(String[] args) {
	int [] arr= {3,2,3};
	System.out.println(majorityElmeent(arr));
	
}

public static int majorityElmeent(int [] arr) {
	Map<Integer,Integer> mp=new HashMap<>();
	
	for(int i=0;i<arr.length;i++) {
		if(!mp.containsKey(arr[i])) {
			mp.put(arr[i], 1);
		}
		else {
			mp.put(arr[i], mp.get(arr[i])+1);
		}
	}
	
	for(int i:mp.keySet()) {
		if(mp.get(i)>arr.length/2) {
			return i;
		}
	}
	return 0;
	
} 
}
