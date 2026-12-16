// Kth Ancestor of a Node in Binary Tree

import java.util.*;

public class KthAncestorofNode {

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

    // Find Kth Ancestor
    public static int kthAncestor(Node root, int node, int k) {
        if (root == null) {
            return -1;
        }

        if (root.data == node) {
            return 0;
        }

        int leftDist = kthAncestor(root.left, node, k);
        int rightDist = kthAncestor(root.right, node, k);

        if (leftDist == -1 && rightDist == -1) {
            return -1;
        }

        int dist = Math.max(leftDist, rightDist) + 1;

        if (dist == k) {
            System.out.println("Kth Ancestor: " + root.data);
        }

        return dist;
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

        int node = 5;
        int k = 2;

        kthAncestor(root, node, k);
    }
}
