package easy.leetcode.java;
import java.util.*;
public class LeetCode345ReverseVovel {
	public static void main(String[] args) {
		
		System.out.println(reverseVowels("leetcode"));
 	}


	
	    public static String reverseVowels(String s) {
	        Set<Character> vowels = new HashSet<>(
	            Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));

	        char[] chars = s.toCharArray();
	        int left = 0;
	        int right = s.length() - 1;

	        while (left < right) {
	            // Move left until a vowel is found
	            while (left < right && !vowels.contains(chars[left])) {
	                left++;
	            }

	            // Move right until a vowel is found
	            while (left < right && !vowels.contains(chars[right])) {
	                right--;
	            }

	            // Swap the vowels
	            char temp = chars[left];
	            chars[left] = chars[right];
	            chars[right] = temp;

	            left++;
	            right--;
	        }

	        return new String(chars);
	    }
	}



