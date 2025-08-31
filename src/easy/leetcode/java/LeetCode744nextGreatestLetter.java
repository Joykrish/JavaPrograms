package easy.leetcode.java;

public class LeetCode744nextGreatestLetter {
	
	public static void main(String[] args) {
		char [] letters = {'c', 'f', 'j'};
			char	target = 'c';
			
			System.out.println(nextGreatestLetter(letters,target));
	}
	
	
	
	    public static char nextGreatestLetter(char[] letters, char target) {
	        int left = 0;
	        int right = letters.length - 1;

	        while (left <= right) {
	            int mid = left + (right - left) / 2;

	            if (letters[mid] <= target) {
	                left = mid + 1; // Search right side
	            } else {
	                right = mid - 1; // Search left side
	            }
	        }

	        // If not found, wrap around to the first element
	        return letters[left % letters.length];
	    }
	}



