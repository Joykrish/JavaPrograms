package easy.leetcode.java;

public class LeetCode557ReverseWord {
	
	public static void main(String[] args) {
		String s="Mr Ding";
		System.out.println(reverseString(s));
		
		
	}
	
	public static String reverseString(String s) {
		String [] arr=s.split(" ");
		String result="";
		for(String str:arr) {
			StringBuffer sb=new StringBuffer(str);
			sb.reverse();
			result=result +" "+sb.toString();
			
			
		}
		return result.trim();
	}

}
