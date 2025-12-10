// Joe Giblin
// December 8th 2025
// Professor Darell Criss

public class Node {
    // variables to store the value of the node, and the left and right children references of the node.
    public int value;
    public Node left;
    public Node right;

    // constructor method for making new nodes.
    public Node (int v) {
        this.value = v;
        this.left = null;
        this.right = null;
    } // end of Node method
} // end of class Node