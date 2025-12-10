// Joe Giblin
// December 8th 2025
// Professor Darell Criss

public class Manager {
    // reference for the beginning of the binary search tree
    private Node overallRoot = null;
    // values to check how many times the search method went left/right
    private int leftCount = 0;
    private int rightCount = 0;

    // constructs a binary search tree object
    public Manager() {
        overallRoot = null;
    } // end of constructor

    // takes the input value, and then passes it to the actual adding method.
    public void add(int v) {
        overallRoot = add(overallRoot, v);
    } // end of initial add method

    public Node add(Node root, int v) {
        // first checks if there is anything at the spot in the binary tree is currently at, creating a new node if there isn't one.
        if (root == null) {
            root = new Node(v);
        } else if (v < root.value) { // checks whether the value to be added is less than or greater than the value of the current node, and goes to the left/right one.
            root.left = add(root.left, v);
        } else if (v > root.value) {
            root.right = add(root.right, v);
        } // end of if else statement

        // if there was a node with the same value as the input, a new node does not get created
        return root;
    } // end of add method

    // returns the value of the least valuable node in the tree
    public int getMin() {
        if (overallRoot == null) {
            System.out.println("Error: no elements in tree");
        } // end of if statement
        return getMin(overallRoot);
    } // end of getMin initial method

    public int getMin(Node root) {
        // if there is a less valuable node to the lett, go to that one. if not, return the value of the current node
        if (root.left == null) {
            return root.value;
        } else {
            return getMin(root.left);
        } // end of if else statement
    } // end of getMin method

    // inputs the value of the node to be removed from the tree
    public void remove(int v) {
        overallRoot = remove(overallRoot, v);
    } // end of remove initial method

    public Node remove(Node root, int v) {
        //checks if there is a node at the current spot and returns null if there isnt, otherwise goes left/right if the value is lower/higher than the current node
        if (root == null) {
            return null;
        } else if (v < root.value) {
            root.left = remove(root.left, v);
        } else if (v > root.value) {
            root.right = remove(root.right, v);
        } else {
            // checks whether or not the node has children and returns the left node in a default with no children, or the one on the side that has children
            // if both sides has children, figures out where the smallest value is on the right side of the tree and replaces the current node with the new node.
            if (root.right == null) {
                return root.left;
            } else if (root.left == null) {
                return root.right;
            } else {
                root.value = getMin(root.right);
                root.right = remove(root.right, root.value);
            } // end of nested if else statement
        } // end of if else statement
        return root;
    } // end of method remove

    // sets the leftcount and rightcount to 0 on initialization, and then calls the main search method.
    public void search(int v) {
        leftCount = 0;
        rightCount = 0;
        overallRoot = search(overallRoot, v);
    } // end of initial search method

    public Node search(Node root, int v) {
        // checks to see if there is elements in the tree first, and then goes to the left node or right node if it's greater than or less than the value 
        if (root == null) {
            return null;
        } else if (v < root.value) {
            leftCount++;
            root.left = search(root.left, v);
        } else if (v > root.value) {
            rightCount++;
            root.right = search(root.right, v);
        } else {
            System.out.println("Your value was found in the tree after " + leftCount + " left turns and " + rightCount + " right turns.");
        } // end of if else statement
        return root;
    } //end of Node search method

    public void printPostOrder() {
        printPostOrder(overallRoot);
    } // end of initial printPostOrder method

    // prints out nodes by going to the very end of the tree first, printing out the value, and then going back up printing the values of the nodes it passed over.
    public void printPostOrder(Node root) {
        if (root == null) return;
        printPostOrder(root.left);
        printPostOrder(root.right);
        System.out.print(root.value + " ");
    } // end of printPostOrder method

    public void printPreOrder() {
        printPreOrder(overallRoot);
    } // end of initial printPreOrder method

    // prints out the value of the node it's currently at, and then goes through all of its children to its left, and then to its right to print out their values.
    public void printPreOrder(Node root) {
        if (root == null) return;
        System.out.print(root.value + " ");
        printPreOrder(root.left);
        printPreOrder(root.right);
    } // end of printPreOrder method

    public void printInOrder() {
        printInOrder(overallRoot);
    } // end of printInOrder method

    // goes to the leftmost node it can find, and then prints out the value, and then checks if there are any children to that node's right to print out the value of.
    public void printInOrder(Node root) {
        if (root == null) return;
        printInOrder(root.left);
        System.out.print(root.value + " ");
        printInOrder(root.right);
    } // end of printInOrder method
} // end of Manager class