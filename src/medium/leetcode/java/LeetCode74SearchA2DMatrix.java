package medium.leetcode.java;

public class LeetCode74SearchA2DMatrix {
	
	public static void main(String[] args) {
		 int [] [] matrix  = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
		 System.out.println(searchA2DMatrix(matrix,25));
		 
		 
	}
	
	public static boolean searchA2DMatrix(int [][]matrix,int target) {
		
		int row=0;
		int col=matrix[0].length-1;
		
		while(col>=0 && row<=matrix.length-1) {
			
			if(matrix[row][col]==target) {
				return true;
			}
			
			else if(target<matrix[row][col]) {
				col--;
			}
			else {
				row++;
			}
			
		}
		return false;
	}

}
