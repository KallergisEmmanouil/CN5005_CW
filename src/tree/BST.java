package src.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import src.data.CSVLoader;

public class BST {

    private Node root = null;

    CSVLoader csvLoader = new CSVLoader();
    ArrayList<ArrayList<Object>> data = csvLoader.readFile();

    public Node rowAction() {

        for(int i = 0; i < data.size(); i++) {
            ArrayList<Object> row = data.get(i);

            String operation = (String) row.get(0);
            int a = (Integer) row.get(1);
            int b = (Integer) row.get(2);

            if(operation.equals("INSERT")) {
                System.out.println("Action " + (i + 1) + ": INSERT " + a);
                root = insertKey(root, a);
            } else if(operation.equals("DELETE")) {
                System.out.println("Action " + (i + 1) + ": DELETE " + a);
                root = deleteNode(root, a);
            } else if(operation.equals("CHANGE")) {
                System.out.println("Action " + (i + 1) + ": CHANGE " + a + " with " + b);
                root = changeKey(root, a, b);
            }
        }
        System.out.println("All actions done!");
        return root;
    }

    public Node getRoot() {
        return root;
    }

    public Node insertKey(Node root, int value) {

        if (root == null) {
            return new Node(value);
        }

        if (value < root.value) {
            root.left = insertKey(root.left, value);
        } else if (value > root.value) {
            root.right = insertKey(root.right, value);
        } else {
            root.count++;
        }
        return root;
    }

    public int countKey(Node root, int value) {

        if (root == null) {
            return 0;
        }

        if (value < root.value) {
            return countKey(root.left, value);
        }
        else if (value > root.value) {
            return countKey(root.right, value);
        }
        else {
            return root.count;
        }
    }

    private Node findMin(Node root) {

        while (root.left != null) {
            root = root.left;
        }

        return root;
    }

    public Node deleteNode(Node root, int value) {

        if (root == null) {
            return null;
        }

        if (value < root.value) {
            root.left = deleteNode(root.left, value);
        }
        else if (value > root.value) {
            root.right = deleteNode(root.right, value);
        }
        else {

            // Case 1: Multiple occurrences
            if (root.count > 1) {
                root.count--;
                return root;
            }

            // Case 2: No left child
            if (root.left == null) {
                return root.right;
            }

            // Case 3: No right child
            if (root.right == null) {
                return root.left;
            }

            // Case 4: Two children
            Node successor = findMin(root.right);

            // Transfer value and count
            root.value = successor.value;
            root.count = successor.count;

            // Remove the entire successor node
            root.right = deleteEntireNode(root.right, successor.value);
        }

        return root;
    }

    private Node deleteEntireNode(Node root, int value) {

        if (root == null) {
            return null;
        }

        if (value < root.value) {
            root.left = deleteEntireNode(root.left, value);
        }
        else if (value > root.value) {
            root.right = deleteEntireNode(root.right, value);
        }
        else {

            if (root.left == null) {
                return root.right;
            }

            if (root.right == null) {
                return root.left;
            }
        }

        return root;
    }

    public boolean deleteKey(Node root, int value) {
        if(countKey(root, value) == 0) {
            return false;
        } else {
            deleteNode(root, value);
            return true;
        }
    }

    public Node changeKey(Node root, int value1, int value2) {
        if (root == null) {
            return null;
        }

        if (value1 < root.value) {
            root.left = changeKey(root.left, value1, value2);
        } else if(value1 > root.value) {
            root.right = changeKey(root.right, value1, value2);
        } else {

            if(value1 == value2) {
                return root;
            } else {
                root = deleteNode(root, value1);
                root = insertKey(root, value2);
            }
        }

        return root;
    }

    public void preOrder(Node root) {
        if (root == null) return;
        System.out.print("(" + root.value + ", " + root.count + ") ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public void inOrder(Node root) {
        if (root == null) return;
        inOrder(root.left);
        System.out.print("(" + root.value + ", " + root.count + ") ");
        inOrder(root.right);
    }

    public void postOrder(Node root) {
        if (root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print("(" + root.value + ", " + root.count + ") ");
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