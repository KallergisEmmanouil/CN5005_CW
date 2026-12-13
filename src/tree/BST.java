package src.tree;

import java.util.LinkedList;
import java.util.Queue;

public class BST {

    int[] values = {50, 30, 70, 20, 40, 60, 80, 50};
    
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
        Node root = null;
        for (int v : values) {
            int count = 0;

            if(count == 0) {
                root = insertBST(root, v);
                count++;
            }
        }
        return root;
    }

    public int countKey(int value) {

        int count = 0;

        for(int v : values) {

            if(value == v) {
                count++;
            }
        }
        return count;
    }

    public void levelOrder(Node root) {

        if (root == null) return;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            int levelSize = q.size();

            for (int i = 0; i < levelSize; i++) {
                Node current = q.poll();
                System.out.print(current.value + " ");

                if (current.left != null) q.add(current.left);
                if (current.right != null) q.add(current.right);
            }

            System.out.println();
        }
    }
}
