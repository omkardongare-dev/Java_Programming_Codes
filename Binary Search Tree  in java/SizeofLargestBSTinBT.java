// Size of Largest BST in Binary Tree

import java.util.*;

public class SizeofLargestBSTinBT {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    // Helper class
    static class Info {
        boolean isBST;
        int size;
        int min;
        int max;

        Info(boolean isBST, int size, int min, int max) {
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }
    }

    static int maxBST = 0;

    // Find largest BST
    public static Info largestBST(Node root) {

        if (root == null) {
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }

        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);

        int size = leftInfo.size + rightInfo.size + 1;
        int min = Math.min(root.data, leftInfo.min);
        int max = Math.max(root.data, rightInfo.max);

        // Check BST condition
        if (leftInfo.isBST && rightInfo.isBST &&
            root.data > leftInfo.max && root.data < rightInfo.min) {

            maxBST = Math.max(maxBST, size);
            return new Info(true, size, min, max);
        }

        return new Info(false, size, min, max);
    }

    public static void main(String[] args) {

        /*
              50
             /  \
           30    60
          / \    / \
        5   20  45  70
                        \
                         80
        */

        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(60);

        root.left.left = new Node(5);
        root.left.right = new Node(20);

        root.right.left = new Node(45);
        root.right.right = new Node(70);
        root.right.right.right = new Node(80);

        largestBST(root);
        System.out.println("Size of Largest BST: " + maxBST);
    }
}
