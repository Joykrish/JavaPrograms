package easy.leetcode.java;

import java.util.LinkedHashMap;
import java.util.Map;

public class Leetcode387firstnonrepeatativeChar {
public static void main(String[] args) {
	System.out.println(findFirstRepeatitiveChar("leetcode"));
}

public static int findFirstRepeatitiveChar(String s) {
	Map<Character,Integer> map=new LinkedHashMap<Character,Integer>();
	for(int i=0;i<s.length();i++) {
		
		if(!map.containsKey(s.charAt(i))) {
			map.put(s.charAt(i), 1);
		}else {
			map.put(s.charAt(i), map.get(s.charAt(i))+1);
		}
		
			
	}
	
for(Character c:map.keySet()) {
	if(map.get(c)==1) {
		return s.indexOf(c);
	}
}
	return -1;
	
	
}
}
