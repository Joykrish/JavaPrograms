package easy.leetcode.java;

public class LeetCode541ReverseStringTwo {
	
	
	
public static void main(String[] args) {
	String s = "abcdefg";
	int k = 2;
	System.out.println(reverseStr(s,k));
}
	  
	
	
	public static String reverseStr(String s, int k) {
	    char[] arr = s.toCharArray();

	    for (int i = 0; i < arr.length; i += 2 * k) { 
	        int left = i;
	        int right = Math.min(i + k - 1, arr.length - 1); // Reverse only first k characters

	        while (left < right) {
	            char temp = arr[left]; 
	            arr[left] = arr[right];
	            arr[right] = temp;
	            left++;
	            right--;
	        }
	    }

	    return new String(arr);
	}


}
