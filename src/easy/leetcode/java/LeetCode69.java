package easy.leetcode.java;

public class LeetCode69 {
	
	public static void main(String[] args) {
		System.out.println(mySqrt(9));
	}
	
	    public static int mySqrt(int x) {
	        if (x < 2) return x;

	        int left = 1, right = x / 2;  
	        int ans = 0;

	        while (left <= right) {
	            int mid = left + (right - left) / 2;

	            // To prevent overflow, use division instead of mid*mid > x
	            if (mid <= x / mid) {
	                ans = mid; // mid is a possible answer
	                left = mid + 1;
	            } else {
	                right = mid - 1;
	            }
	        }

	        return ans;
	    }
	}


