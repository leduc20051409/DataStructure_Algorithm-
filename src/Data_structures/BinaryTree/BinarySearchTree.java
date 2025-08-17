package Data_structures.BinaryTree;

public class BinarySearchTree {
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

    public void inOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public void insert(int value) {
        root = insert(root, value);
    }

    public TreeNode insert(TreeNode root, int value) {
        if (root == null) {
            root = new TreeNode(value);
            return root;
        }
        if (value < root.data) {
            root.left = insert(root.left, value);
        } else {
            root.right = insert(root.right, value);
        }
        return root;
    }

    public TreeNode search(TreeNode root, int key) {
        if (root == null || root.data == key) {
            return root;
        }
        if (key < root.data) {
            return search(root.left, key);
        } else {
            return search(root.right, key);
        }
    }

    public TreeNode search(int key) {
        TreeNode current = root;
        while (current != null) {
            if (key < current.data) {
                if (current.left == null) {
                    return current;
                }
                current = current.left;
            } else if (key > current.data) {
                if (current.right == null) {
                    return current;
                }
                current = current.right;
            } else {
                return current;
            }
        }
        return null;
    }

    public void delete(int key) {
        root = deleteNode(root, key);
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (key < root.data) {
            root.left = deleteNode(root.left, key);
            return root;
        } else if (key > root.data) {
            root.right = deleteNode(root.right, key);
            return root;
        } else {
            if (root.left == null && root.right == null) {
                return null;
            }
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }
            TreeNode smallest = findSmallest(root.right);
            root.data = smallest.data;
            root.right = deleteNode(root.right, smallest.data);
            return root;
        }
    }

    private TreeNode findSmallest(TreeNode node) {
        if (node.left == null) {
            return node;
        } else {
            return findSmallest(node.left);
        }
    }


    /**
     * @param length return length of left path and right path
     * @return longest length of both paths in the tree
     */
    private int length = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        calculated(root);
        return length;
    }

    private int calculated(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = calculated(root.left);
        int right = calculated(root.right);
        length = Math.max(length, left + right);

        return Math.max(left, right) + 1;
    }

    /**
     * This method checks if the subtree rooted at 'subRoot' is a part of the tree
     * rooted at 'root'.
     * @param root The root of the current subtree in the larger tree that you want
     *             to search within.
     * @param subRoot The root of the subtree that you want to check for existence
     *                within the larger tree.
     * @retur  n true if the tree rooted at 'subRoot' is a subtree of the tree rooted
     *         at 'root', otherwise false.
     */
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null && subRoot == null) {
            return true;
        }
        if (root == null || subRoot == null) {
            return false;
        }
        if (isSame(root, subRoot)) {
            return true;
        }
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean isSame(TreeNode root, TreeNode subRoot) {
        if (root == null && subRoot == null) {
            return true;
        }
        if (root == null || subRoot == null) {
            return false;
        }
        if (root.data != subRoot.data) {
            return false;
        }
        return isSame(root.left, subRoot.left) && isSame(root.right, subRoot.right);
    }


    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(9);
        bst.insert(3);
        bst.insert(2);
        bst.insert(23);
        bst.insert(5);
        bst.insert(7);
        bst.insert(6);
        bst.insert(27);

        bst.inOrder(bst.root);
        System.out.println();
        bst.delete(6);
        bst.inOrder(bst.root);

    }
}
