package easy.leetcode.java;

public class LeetCode1897RedistributeCharacters {
	
	public static void main(String[] args) {
		
		String [] arr={"abc","aabc","bc"};
		
		System.out.println(makeEqual(arr));
		
	}
	
	    public static boolean makeEqual(String[] words) {
	        int[] count = new int[26]; // For 'a' to 'z'
	        
	        for (String word : words) {
	            for (char c : word.toCharArray()) {
	                count[c - 'a']++;
	            }
	        }
	        
	        int n = words.length;
	        for (int freq : count) {
	            if (freq % n != 0) {
	                return false;
	            }
	        }
	        
	        return true;
	    }
	}


