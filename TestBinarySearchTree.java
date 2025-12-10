// Joe Giblin
// December 8th 2025
// Professor Darell Criss

public class TestBinarySearchTree {
    public static void main(String[] args) {
        // creates a binary tree to use to test that it's working properly
        Manager binaryTree = new Manager();

        // adding in values in the order they're stored in a binary tree
        binaryTree.add(4);
        binaryTree.add(2);
        binaryTree.add(1);
        binaryTree.add(3);
        binaryTree.add(6);
        binaryTree.add(7);
        binaryTree.add(5);
        
        /*for (int i = 0; i < 20; i++) {
            binaryTree.add((int) Math.floor(Math.random() * 500));
        }

        for (int i = 0; i < 500; i++) {
            binaryTree.search((int) Math.floor(Math.random() * 500));
        }*/

        // testing to ensure the print in pre/in/post order methods are working properly
        binaryTree.printPostOrder();
        System.out.println();
        binaryTree.printInOrder();
        System.out.println();
        binaryTree.printPreOrder();

        // testing to ensure the remove method is working properly
        binaryTree.remove(6);

        // testing to ensure the remove method worked properly
        System.out.println();
        binaryTree.printPostOrder();
        System.out.println();
        binaryTree.printInOrder();
        System.out.println();
        binaryTree.printPreOrder();
    } // end of main method
} // end of class TestBinarySearchTree