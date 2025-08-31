package easy.leetcode.java;

public class LeetCode125 {
	
	public static void main(String[] args) {
		
		
		System.out.println(isPalindrome("race a car"));
	}
	
	
	    public static boolean isPalindrome(String s) {
	        if (s == null) return false;

	        int left = 0;
	        int right = s.length() - 1;

	        while (left < right) {
	            // Move left index to next alphanumeric character
	            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
	                left++;
	            }

	            // Move right index to previous alphanumeric character
	            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
	                right--;
	            }

	            // Compare characters ignoring case
	            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
	                return false;
	            }

	            left++;
	            right--;
	        }

	        return true;
	    }
	}



