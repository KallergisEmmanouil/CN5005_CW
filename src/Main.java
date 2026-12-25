package src;

import src.data.CSVLoader;
import src.tree.BST;
import src.tree.Node;

public class Main {

    public static void main(String[] args) {

        BST bst = new BST();

        Node root = null;

        root = bst.insertBST(root, 50);
        root = bst.insertBST(root, 30);
        root = bst.insertBST(root, 70);
        root = bst.insertBST(root, 20);
        root = bst.insertBST(root, 40);
        root = bst.insertBST(root, 60);
        root = bst.insertBST(root, 80);
        root = bst.insertBST(root, 70);
        root = bst.insertBST(root, 70);
        root = bst.insertBST(root, 60);

        if(root == null) {
            System.out.println("null");
        } else {
            System.out.println("Initial tree:");
            bst.levelOrder(root);
        }

        System.out.println("\nCount of 70: " + bst.countKey(root, 70));
        System.out.println("\nDeletion of 70: " + bst.deleteKey(root, 70));
        System.out.println("\nCount of 70: " + bst.countKey(root, 70));
        System.out.println("\nDeletion of 100: " + bst.deleteKey(root, 100) + "\n\n");

        CSVLoader csvload = new CSVLoader();
        System.out.println(csvload.readFile());
    }
} 
