package easy.leetcode.java;

public class LeetCode231PowerOf2 {

public static void main(String[] args) {
	System.out.println(powerOf2(16));
}


public static boolean powerOf2(int n) {
	
	if(n<1) return false;
	if(n==1) return true;
	while(n%2==0) {
		n=n/2;
	}
	
	if(n==1) {
		return true;
	}
	else 
		return false;
}
}