package easy.leetcode.java;



public class LeetCode83RemoveDuplicateSortedList {
	
	
	public static void main(String[] args) {
		
	}
	
	public MergeSortedListsOne deleteDuplicates(MergeSortedListsOne head) {
	    MergeSortedListsOne current = head;

	    while (current != null && current.next != null) {
	        if (current.val == current.next.val) {
	            current.next = current.next.next; // Remove duplicate
	        } else {
	            current = current.next; // Move to next node
	        }
	    }

	    return head;
	}


}
