# This is about how to implement Binary Tree in Java
The Tree data structure is similar to Linked Lists in that each node contains data and can be linked to other nodes.
Trees however, are different. In a Tree, a single element can have multiple 'next' elements, allowing the data structure to branch out in various directions.

The data structure is called a "tree" because it looks like a tree, only upside down, just like in the image below.

![BinaryTree](Docs/images/Binary_Tree.jpeg)
---
---
## Basic Structure

```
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
```

---
## Tree Terminology and Definitions

### 1. **Root Node**
The `root node` is the first node in a tree. It serves as the starting point from which all other nodes descend.

### 2. **Edge**
An `edge` is the link that connects one node to another in the tree.

### 3. **Parent Node & Child Node**
- A `parent node` has links (edges) to one or more **child nodes**.
- `Internal nodes` are another term for parent nodes. These nodes are not leaves and have at least one child.

### 4. **Leaf Node**
A `leaf node` (or simply `leaf`) is a node with no children. These are the terminal nodes at the end of a tree branch.

### 5. **Tree Height**
The `height of a tree` is the maximum number of edges from the root node to any leaf node.  
For example, in the diagram above, the height of the tree is **3**.

### 6. **Height of a Node**
The `height of a node` is the maximum number of edges from that node to any of its descendant leaf nodes.

### 7. **Tree Size**
The `size of a tree` is the total number of nodes in the tree.



