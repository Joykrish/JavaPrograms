package easy.leetcode.java;

public class LeetCodeNinePalinodrome {
	
	public static void main(String[] args) {
		int number=1211215;
		
		System.out.println(isPalindrome(number));
	}
	
	public static boolean isPalindrome(int n) {
		int original=n;
		if(n<0 && (n%10==0 && n!=0)) {
			return false;
		}
		int rev=0;
		while(n!=0) {
			int reminder=n%10;
			rev=(rev*10)+reminder;
			n=n/10;
		}
		System.out.println("Reverse is: "+rev);
		if(rev==original) {
			return true;
		}
		return false;
	}
	
	

}
