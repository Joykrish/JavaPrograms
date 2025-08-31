package easy.leetcode.java;


class MergeSortedListsOne {
    int val;
    MergeSortedListsOne next;
    MergeSortedListsOne() {}
    MergeSortedListsOne(int val) { this.val = val; }
    MergeSortedListsOne(int val, MergeSortedListsOne next) { this.val = val; this.next = next; }
}

public class MergeSortedListsOne {
	
	
	 // Main method to run and test
    public static void main(String[] args) {
        // Creating list1: 1 -> 2 -> 4
        MergeSortedListsOne list1 = new MergeSortedListsOne(1, new MergeSortedListsOne(2, new MergeSortedListsOne(4)));

        // Creating list2: 1 -> 3 -> 4
        MergeSortedListsOne list2 = new MergeSortedListsOne(1, new MergeSortedListsOne(3, new MergeSortedListsOne(4)));

        // Merging
        MergeSortedListsOne result = mergeTwoLists(list1, list2);

        // Printing result
        System.out.print("Merged List: ");
        printList(result);
    }
    
    public static MergeSortedListsOne mergeTwoLists(MergeSortedListsOne list1, MergeSortedListsOne list2) {
        MergeSortedListsOne dummy = new MergeSortedListsOne(-1);
        MergeSortedListsOne current = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }

        current.next = (list1 != null) ? list1 : list2;

        return dummy.next;
    }

    // Helper method to print linked list
    public static void printList(MergeSortedListsOne head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

   
}
