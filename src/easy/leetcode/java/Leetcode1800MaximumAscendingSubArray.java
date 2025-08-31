package easy.leetcode.java;

public class Leetcode1800MaximumAscendingSubArray {
	public static void main(String[] args) {
		int [] arr={10,20,30,5,10,50};
		
		System.out.println(maxSubArray(arr));
		
	}
	
	
	public static int maxSubArray(int [] arr) {
		
		int max=arr[0];
		int currentMax=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i-1]<arr[i]) {
				currentMax+=arr[i];
			}
			else {
				max=Math.max(currentMax, max);
				currentMax=arr[i];
			}
		}
		max=Math.max(currentMax, max);
		
		return max;
	}

}
