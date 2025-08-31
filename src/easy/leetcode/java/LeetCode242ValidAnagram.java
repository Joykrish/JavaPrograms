package easy.leetcode.java;

import java.util.HashMap;
import java.util.Map;

public class LeetCode242ValidAnagram {
	
	public static void main(String[] args) {
		String a= "anagram", b = "nagaram";
		System.out.println(isAnagram(a,b));  
	}
	
	public static boolean  isAnagram(String a,String b) {
		Map<Character,Integer> stringOne=new HashMap<Character,Integer>();
		Map<Character,Integer> stringTwo=new HashMap<Character,Integer>();
		
		if(a.length()!=b.length()) {
			return false;
		}
		else {
		
		for(int i=0;i<a.length();i++) {
		if(!stringOne.containsKey(a.charAt(i))){
			stringOne.put(a.charAt(i), 1);
		}else {
			stringOne.put(a.charAt(i), stringOne.get(a.charAt(i))+1);
		}
		
		if(!stringTwo.containsKey(b.charAt(i))){
			stringTwo.put(b.charAt(i), 1);
		}else {
			stringTwo.put(b.charAt(i), stringTwo.get(b.charAt(i))+1);
		}
		}
		
	}
		return stringOne.equals(stringTwo);
	}
}
