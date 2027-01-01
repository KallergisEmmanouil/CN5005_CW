package src;

import src.tree.BST;
import src.tree.Node;

public class Main {

    public static void main(String[] args) {

        BST bst = new BST();

        Node root = bst.rowAction();

        System.out.println("Count of 250: " + bst.countKey(root, 250));

        if(root == null) {
            System.out.println("null");
        } else {
            System.out.println("Initial tree:");
            bst.levelOrder(root);
        }
    }
}