// Binary Search Tree in java

import java.util.*;

public class BSTinJava {

    // Node class
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    // Insert node in BST
    static Node insert(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }

        if (val < root.data) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }

        return root;
    }

    public static void main(String[] args) {

        Node root = null;

        root = insert(root, 10);
        root = insert(root, 5);
        root = insert(root, 15);

        System.out.println("BST created successfully");
    }
}
