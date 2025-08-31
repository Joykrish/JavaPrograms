package easy.leetcode.java;

public class LeetCode1572PrintSumOfDiagonals {
	
	
	public static void main(String[] args) {
		int[][] mat = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {7, 8, 9}
	        };
		
		System.out.println(diagonalSum(mat));
	}
	
	    public static int diagonalSum(int[][] mat) {
	        int n = mat.length;
	        int sum = 0;

	        for (int i = 0; i < n; i++) {
	            // Primary diagonal
	            sum += mat[i][i];
	            
	            // Secondary diagonal
	           sum += mat[i][n - 1 - i];
	        }

	        // If n is odd, subtract the center element (counted twice)
	        if (n % 2 == 1) {
	            sum -= mat[n / 2][n / 2];
	        }

	        return sum;
	    }
	


}
