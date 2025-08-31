package easy.leetcode.java;

public class Leetcode443StringCompression {
	
	public static void main(String[] args) {
		char [] arr = {'a'};
		
		System.out.println(compress(arr));
	}
	
	
	    public static int compress(char[] chars) {
	        int index = 0;   // Pointer to write
	        int i = 0;       // Pointer to read
	        
	        while (i < chars.length) {
	            char currentChar = chars[i];
	            int count = 0;
	            
	            // Count frequency of the same char
	            while (i < chars.length && chars[i] == currentChar) {
	                i++;
	                count++;
	            }
	            
	            // Write the character  
	            chars[index++] = currentChar;
	            
	            // Write the count if greater than 1
	            if (count > 1) {
	                for (char c : Integer.toString(count).toCharArray()) {
	                    chars[index++] = c;
	                }
	            }
	        }
	        return index;
	    }
	  


}
