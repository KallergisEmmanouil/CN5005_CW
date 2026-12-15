package src.tree;

public class Node {
    
    public int value;
    public int count;
    public Node left;
    public Node right;

    public Node(int value) {
        this.value = value;
        this.count = 1;
    }
}
