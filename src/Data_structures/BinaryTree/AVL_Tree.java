package Data_structures.BinaryTree;

public class AVL_Tree {
    private Node root;

    private static class Node {
        private Node left;
        private Node right;
        private int data;
        private int height;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
            this.height = 1;
        }
    }

    private AVL_Tree() {
        this.root = null;
    }

    private int getHeight(Node node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }

    private int getBalance(Node node) {
        if (node == null) {
            return 0;
        }
        return getHeight(node.left) - getHeight(node.right);
    }

    public void insert(int data) {
        root = insert(root, data);
    }

    private Node rightRotate(Node node) {
        Node temp = node.left;
        Node t = temp.right;

        temp.right = node;
        node.left = t;
        node.height = Math.max(getHeight(node.left), getHeight(node.right)) + 1;
        temp.height = Math.max(getHeight(temp.left), getHeight(temp.right)) + 1;
        return temp;
    }

    private Node leftRotate(Node node) {
        Node temp = node.right;
        Node t = temp.left;

        temp.left = node;
        node.right = t;
        node.height = Math.max(getHeight(node.left), getHeight(node.right)) + 1;
        temp.height = Math.max(getHeight(temp.left), getHeight(temp.right)) + 1;
        return temp;
    }

    private Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }

        root.height = Math.max(getHeight(root.left), getHeight(root.right)) + 1;
        int balance = getBalance(root);
        //LL-case
        if (balance > 1 && data < root.left.data) {
            return rightRotate(root);
        }
        //RR-case
        if (balance < -1 && data > root.right.data) {
            return leftRotate(root);
        }
        //LR-case
        if (balance > 1 && data > root.left.data) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }
        //RL-case
        if (balance < -1 && data < root.right.data) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }


    public void inOrder(Node root) {
        if (root == null) {
            return;
        }
        else {
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }
    }

    public static void main(String[] args) {
        AVL_Tree tree = new AVL_Tree();
        tree.insert(1);
        tree.insert(2);
        tree.insert(3);
        tree.insert(4);
        tree.insert(5);
        tree.insert(6);
        tree.inOrder(tree.root);
    }
}
