package Data_structures.BinaryTree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Binary_Tree {
	private TreeNode root;

	private class TreeNode {
		private TreeNode left;
		private TreeNode right;
		private int data;

		public TreeNode(int data) {
			this.data = data;
			this.left = null;
			this.right = null;
		}
	}

	public void creatBinaryTree() {
		TreeNode first = new TreeNode(1);
		TreeNode second = new TreeNode(2);
		TreeNode third = new TreeNode(3);
		TreeNode four = new TreeNode(4);
		TreeNode five = new TreeNode(5);
		TreeNode six = new TreeNode(6);
		TreeNode seven = new TreeNode(7);

		root = first;// root --> first

		first.left = second;
		first.right = third;

		second.left = four;
		second.right = five;

		third.left = six;
		third.right = seven;
	}

	public void preOrder(TreeNode root) {
		if (root == null) {
			return;
		} else {
			System.out.print(root.data + " ");
			preOrder(root.left);
			preOrder(root.right);
		}
	}

	public void preOrder() {
		if (root == null) {
			return;
		}
		Stack<TreeNode> stack = new Stack<Binary_Tree.TreeNode>();
		stack.push(root);

		while (!stack.isEmpty()) {
			TreeNode temp = stack.pop();
			System.out.print(temp.data + " ");
			if (temp.right != null) {
				stack.push(temp.right);
			}
			if (temp.left != null) {
				stack.push(temp.left);
			}

		}
	}

	public void inOrder(TreeNode root) {
		if (root == null) {
			return;
		}
		inOrder(root.left);
		System.out.print(root.data + " ");
		inOrder(root.right);
	}

	public void inOrder() {
		if (root == null) {
			return;
		}
		Stack<TreeNode> stack = new Stack<Binary_Tree.TreeNode>();
		TreeNode temp = root;
		while (!stack.isEmpty() || temp != null) {
			if (temp != null) {
				stack.push(temp);
				temp = temp.left;
			} else {
				temp = stack.pop();
				System.out.print(temp.data + " ");
				temp = temp.right;
			}
		}
	}

	public void postOrder(TreeNode root) {
		if (root == null) {
			return;
		}
		preOrder(root.left);
		preOrder(root.right);
		System.out.print(root.data + " ");
	}

	public void leverOrder() {
		if (root == null) {
			return;
		}
		Queue<TreeNode> queue = new LinkedList<Binary_Tree.TreeNode>();
		queue.offer(root);
		while (!queue.isEmpty()) {
			TreeNode temp = queue.poll();
			System.out.print(temp.data + " ");
			if (temp.left != null) {
				queue.offer(temp.left);
			}
			if (temp.right != null) {
				queue.offer(temp.right);
			}
		}
	}

	public int findMax(TreeNode root) {
		if (root == null) {
			return Integer.MIN_VALUE;
		}
		int result = root.data;
		int left = findMax(root.left);
		int right = findMax(root.right);
		if (left > right) {
			result = left;
		}
		if (right > left) {
			result = right;
		}
		return result;
	}

	public int countNodes(TreeNode root) {
		if(root == null){
			return 0;
		}
		int left = countNodes(root.left);
		int right = countNodes(root.right);
		return left + right + 1;
	}

	/**
	 * finding if a value is present in the tree
	 * @param root is the first node of tree
	 * @param targetSum is value which user want to find
	 * @return true if targetSum in the tree or else return false
	 */
	public boolean hasPathSum(TreeNode root, int targetSum) {
		if (root == null) {
			return false;
		}
		if(root.left == null && root.right == null){
			return root.data == targetSum;
		}
		boolean left = hasPathSum(root.left, targetSum - root.data);
		boolean right = hasPathSum(root.right, targetSum - root.data);
		return left || right;
	}

	/**
	 * determine if tree is balanced
	 * @param root is first node of the tree
	 * @return false if the height difference between the left and right subtree is more than 1
	 */
	public boolean isBalanced(TreeNode root) {
		if (root == null) {
			return true;
		}
		if(height(root) == -1){
			return false;
		}
		return true;
	}

	public int height(TreeNode root){
		if(root == null){
			return 0;
		}
		int left = height(root.left);
		int right = height(root.right);
		if(left == -1 || right == -1){
			return -1;
		}
		if(Math.abs(left - right) > 1){
			return -1;
		}
		return Math.max(left, right) + 1;
	}

	public static void main(String[] args) {
		Binary_Tree binary_tree = new Binary_Tree();
		binary_tree.creatBinaryTree();
		binary_tree.preOrder(binary_tree.root);
		System.out.println();
		System.out.println(binary_tree.hasPathSum(binary_tree.root, 10));
		System.out.println(binary_tree.isBalanced(binary_tree.root));
	}
}
