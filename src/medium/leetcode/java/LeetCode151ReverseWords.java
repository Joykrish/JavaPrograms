package medium.leetcode.java;

public class LeetCode151ReverseWords {
	
	public static void main(String[] args) {
		
		String str="a good   example";
		
		System.out.println(reverseString(str));
		
	}
	
	public static String reverseString(String str) {
		
		String [] arr=str.trim().split("\\s+");
		
		StringBuffer sb=new StringBuffer();
		
		for(int i=arr.length-1;i>=0;i--) {
			sb.append(arr[i]);
			
			if(i!=0) {
				sb.append(" ");
			}
		}
		
		return sb.toString();
		
	}

}
