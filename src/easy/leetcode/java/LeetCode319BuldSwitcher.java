package easy.leetcode.java;

public class LeetCode319BuldSwitcher {
	public static void main(String[] args) {
		System.out.println(bulbSwitcher(3));
	}
	
	public static int  bulbSwitcher(int n) {
		
		int count=0;
		int i=1;
		while(i*i<=n) {
			count++;
			i++;
			
		}
		return count;

}
}