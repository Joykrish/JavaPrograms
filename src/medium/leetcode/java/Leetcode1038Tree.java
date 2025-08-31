package medium.leetcode.java;

public class Leetcode1038Tree {

	class TreeNode {
		int val;
		TreeNode left;
		TreeNode right;

		TreeNode() {
		}

		TreeNode(int val) {
			this.val = val;
		}

		TreeNode(int val, TreeNode left, TreeNode right) {
			this.val = val;
			this.left = left;
			this.right = right;
		}
	}

	int sum = 0;

	public TreeNode bstToGst(TreeNode root) {
		reverseTraverse(root);
		return root;
	}

	public void reverseTraverse(TreeNode root) {
		if (root == null)
			return;

		reverseTraverse(root.right);
		sum += root.val;
		root.val = sum;
		reverseTraverse(root.left);
	}

	// ✅ Main method to run the program
	public static void main(String[] args) {
		Leetcode1038Tree solution = new Leetcode1038Tree();

		// 🔧 Create sample input tree (same as Leetcode example)
		TreeNode root = solution.new TreeNode(4);
		root.left = solution.new TreeNode(1);
		root.right = solution.new TreeNode(6);
		root.left.left = solution.new TreeNode(0);
		root.left.right = solution.new TreeNode(2);
		root.left.right.right = solution.new TreeNode(3);
		root.right.left = solution.new TreeNode(5);
		root.right.right = solution.new TreeNode(7);
		root.right.right.right = solution.new TreeNode(8);

		// 🧠 Convert BST to Greater Tree
		TreeNode updatedRoot = solution.bstToGst(root);

		// 📦 Print the updated tree (in-order traversal)
		System.out.println("In-order traversal of Greater Tree:");
		printInOrder(updatedRoot);
	}

	// 🖨️ Helper method to print tree in-order
	public static void printInOrder(TreeNode root) {
		if (root == null) return;
		printInOrder(root.left);
		System.out.print(root.val + " ");
		printInOrder(root.right);
	}
}
