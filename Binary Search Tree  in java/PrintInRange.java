// Print Nodes in Range in Binary Search Tree (BST)

import java.util.*;

public class PrintInRange {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    // Insert into BST
    public static Node insert(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }

        if (root.data > val) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }
        return root;
    }

    // Print nodes in range [k1, k2]
    public static void printInRange(Node root, int k1, int k2) {
        if (root == null) {
            return;
        }

        // If node lies in range
        if (root.data >= k1 && root.data <= k2) {
            printInRange(root.left, k1, k2);
            System.out.print(root.data + " ");
            printInRange(root.right, k1, k2);
        }
        // If node is greater than k2
        else if (root.data > k2) {
            printInRange(root.left, k1, k2);
        }
        // If node is smaller than k1
        else {
            printInRange(root.right, k1, k2);
        }
    }

    public static void main(String[] args) {

        int values[] = { 5, 1, 3, 4, 2, 7 };
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]);
        }

        int k1 = 2, k2 = 5;
        System.out.print("Nodes in range: ");
        printInRange(root, k1, k2);
    }
}
