package easy.leetcode.java;
import java.util.*;
public class LeetCode13RomanToInteger {
	

	
	    public static void main(String[] args) {
	        String roman = "MCMXCIV";
	        System.out.println("Integer value: " + romanToInt(roman)); // Output: 1994
	    }

	    public static int romanToInt(String s) {
	        Map<Character, Integer> map = new HashMap<>();
	        map.put('I', 1);
	        map.put('V', 5);
	        map.put('X', 10);
	        map.put('L', 50);
	        map.put('C', 100);
	        map.put('D', 500);
	        map.put('M', 1000);

	        int result = 0;

	        for (int i = 0; i < s.length(); i++) {
	            int value = map.get(s.charAt(i));

	            // If next value is greater, subtract current
	            if (i + 1 < s.length() && map.get(s.charAt(i + 1)) > value) {
	                result -= value;
	            } else {
	                result += value;
	            }
	        }

	        return result;
	    }
	}



