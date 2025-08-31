package easy.leetcode.java;
import java.util.HashMap;
public class LeetCode219 {
	
	
public static void main(String[] args) {
int [] arr= {1, 2, 3,5,8,9,5,11,1,6};

System.out.println(containsNearbyDuplicate(arr,3));
}
	
	    public static boolean containsNearbyDuplicate(int[] nums, int k) {
	        HashMap<Integer, Integer> map = new HashMap<>(); // num -> index

	        for (int i = 0; i < nums.length; i++) {
	            if (map.containsKey(nums[i])) {
	                int prevIndex = map.get(nums[i]);
	                if (i - prevIndex <= k) {
	                    return true;
	                }
	            }
	            map.put(nums[i], i); // always update the latest index
	        }

	        return false;
	    }
	}



