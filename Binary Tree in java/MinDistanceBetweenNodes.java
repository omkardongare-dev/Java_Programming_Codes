// Minimum Distance Between Two Nodes in Binary Tree
// using LCA + recursion.

import java.util.*;

public class MinDistanceBetweenNodes {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    // Lowest Common Ancestor
    public static Node lca(Node root, int n1, int n2) {
        if (root == null) {
            return null;
        }

        if (root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftLCA = lca(root.left, n1, n2);
        Node rightLCA = lca(root.right, n1, n2);

        if (leftLCA != null && rightLCA != null) {
            return root;
        }

        return (leftLCA != null) ? leftLCA : rightLCA;
    }

    // Distance from LCA to given node
    public static int distance(Node root, int n) {
        if (root == null) {
            return -1;
        }

        if (root.data == n) {
            return 0;
        }

        int leftDist = distance(root.left, n);
        if (leftDist != -1) {
            return leftDist + 1;
        }

        int rightDist = distance(root.right, n);
        if (rightDist != -1) {
            return rightDist + 1;
        }

        return -1;
    }

    // Minimum Distance Between Two Nodes
    public static int minDistance(Node root, int n1, int n2) {
        Node lca = lca(root, n1, n2);

        int d1 = distance(lca, n1);
        int d2 = distance(lca, n2);

        return d1 + d2;
    }

    public static void main(String[] args) {

        /*
                1
               / \
              2   3
             / \   \
            4   5   6
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        int n1 = 4;
        int n2 = 6;

        System.out.println("Minimum Distance: " + minDistance(root, n1, n2));
    }
}
