package easy.leetcode.java;
import java.util.PriorityQueue;
import java.util.Collections;
public class Leetcode1046LastStoneWeight {
	
	
	public static void main(String[] args) {
		int [] arr= {2,7,4,1,8,1};
		
		System.out.println(lastStoneWeight(arr));
	}
	
 
	
	    public static int lastStoneWeight(int[] stones) {
	        // Max-heap using reverse order
	        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

	        // Add all stones to the max-heap
	        for (int stone : stones) {
	            maxHeap.add(stone);
	        }

	        // Process the stones
	        while (maxHeap.size() > 1) {
	            int stone1 = maxHeap.poll(); // Heaviest
	            int stone2 = maxHeap.poll(); // Second heaviest

	            if (stone1 != stone2) {
	                maxHeap.add(stone1 - stone2); // Push the difference back
	            }
	            // If equal, both destroyed — nothing to add back
	        }

	        // If one stone left, return it. If none, return 0.
	        return maxHeap.isEmpty() ? 0 : maxHeap.poll();
	    }
	}



