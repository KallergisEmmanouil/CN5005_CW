package src.tree;

public class BST {
    
    public Node insertBST(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }
        if (value < root.value) {
            root.left = insertBST(root.left, value);
        } else if (value > root.value) {
            root.right = insertBST(root.right, value);
        }
        return root;
    }

    public Node createNumericBST() {
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        Node root = null;
        for (int v : values) {
            root = insertBST(root, v);
        }
        return root;
    }
}
