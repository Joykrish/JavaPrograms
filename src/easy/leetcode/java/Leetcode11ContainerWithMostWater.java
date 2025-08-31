package easy.leetcode.java;

public class Leetcode11ContainerWithMostWater {
	public static void main(String[] args) {
		int [] n={1,8,6,2,5,4,8,3,7};
		
		System.out.println(containMostWithWater(n));
		
		
	}
	
	public static int containMostWithWater(int [] arr) {
		int l=0;
		int r=arr.length-1;
		int maxCapacity=0;
		while(l<r) {
			int height=Math.min(arr[l], arr[r]);
			int width=r-l;
			int currentCapacity=height*width;
			
			maxCapacity=Math.max(maxCapacity, currentCapacity);
			
			if(arr[l]<arr[r]) {
				l++;
			}
			else {
				r--;
			}
		}
		return maxCapacity;
	}

}
