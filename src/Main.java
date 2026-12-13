package src;
import src.tree.BST;
import src.tree.Node;

public class Main {

    public static void main(String[] args) {

        BST bst = new BST();

        Node tree = bst.createNumericBST();
        
        System.out.println(tree.value + " " + tree.left.value + " " + tree.right.value + " ");

        System.out.println(bst.countKey(70) + "\n");
        System.out.println(bst.countKey(70) + "\n");

        bst.levelOrder(tree);
    }
}