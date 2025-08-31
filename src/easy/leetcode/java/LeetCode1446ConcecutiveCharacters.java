package easy.leetcode.java;

public class LeetCode1446ConcecutiveCharacters {
	public static void main(String[] args) {
		String s = "abbcccddddeeeeedcba";
		System.out.println(concecutiveCharacters(s));
		
	}
	
	public static int concecutiveCharacters(String s) {
		int count=1;
		int max=1;
		
		for(int i=1;i<s.length();i++) {
 			char currentChar=s.charAt(i);
			char previousChar=s.charAt(i-1);
			
			if(currentChar==previousChar) {
				count++;
			}
			else {
				max=Math.max(max, count);
				count=1;
			}
		}
		return max=Math.max(max, count);
	}

}
