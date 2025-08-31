package medium.leetcode.java;

public class LeetCode33SearchinRotatedSortedArray {
	
	public static void main(String[] args) {
		
		int [] arr= {4,5,6,7,0,1,2};
		
		System.out.println(searchInRotatedArray(arr,3));
	}
	
	public static int searchInRotatedArray(int [] arr,int target) {
		int start=0;
		int end=arr.length-1;
		
		while(start<=end) {
			int mid=(start+end)/2;
			
			if(arr[mid]==target) {
				return mid;
			}else if(arr[start]<=arr[mid]) {
				if(target<arr[mid] && target>=arr[start]) {
					end=mid-1;
				}
				else {
					start=mid+1;
				}
				
			}
			else {
				if(target>arr[mid] && target<=arr[end]) {
					start=mid+1;
				}
				else {
					end=mid-1;
				}
				
			}
			
		}
		
		
		return -1;
	}

}
