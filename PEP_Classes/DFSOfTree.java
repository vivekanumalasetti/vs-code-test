package PEP_Classes;
import java.util.*;

class Node {
    int data;
    Node left, right;

    // Constructor to create a new node
    public Node(int item) {
        data = item;
        left = right = null;
    }
}

class BinaryTree {
    Node root;

    // Constructor to create a binary tree
    public BinaryTree() {
        root = null;
    }

    // Insert a new node with the given data
    public void insert(int data) {
        root = insertRec(root, data);
    }

    // A recursive function to insert a new node
    private Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }

        // Otherwise, recur down the tree
        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }

        // return the (unchanged) node pointer
        return root;
    }

    // In-order traversal of the tree
    public void inorder() {
        inorderRec(root);
    }

    // A recursive function to perform in-order traversal
    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left); // Traverse left subtree
            System.out.print(root.data + " "); // Visit the node
            inorderRec(root.right); // Traverse right subtree
        }
    }

    // Pre-order traversal of the tree
    public void preorder() {
        preorderRec(root);
    }

    // A recursive function to perform pre-order traversal
    private void preorderRec(Node root) {
        if (root != null) {
            System.out.print(root.data + " "); // Visit the node
            preorderRec(root.left); // Traverse left subtree
            preorderRec(root.right); // Traverse right subtree
        }
    }

    // Post-order traversal of the tree
    public void postorder() {
        postorderRec(root);
    }

    // A recursive function to perform post-order traversal
    private void postorderRec(Node root) {
        if (root != null) {
            postorderRec(root.left); // Traverse left subtree
            postorderRec(root.right); // Traverse right subtree
            System.out.print(root.data + " "); // Visit the node
        }
    }
}

public class DFSOfTree {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        tree.insert(50);
        tree.insert(40);
        tree.insert(30);
        tree.insert(60);
        tree.insert(70);
        tree.insert(80);
        tree.insert(20);
        tree.insert(10);
        tree.insert(90);

        System.out.println("Pre-Order of a Tree : ");
        tree.preorder();

        System.out.println("\nIn-Order of a Tree : ");
        tree.inorder();

        System.out.println("\nPost-Order of a Tree : ");
        tree.postorder();
    }
}

