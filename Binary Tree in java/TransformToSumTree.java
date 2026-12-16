// Transform to Sum Tree
// Each node contains sum of values of left and right subtrees
// Original node value is replaced by this sum

import java.util.*;

public class TransformToSumTree {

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

    // Transform to Sum Tree
    public static int transform(Node root) {
        if (root == null) {
            return 0;
        }

        int leftSum = transform(root.left);
        int rightSum = transform(root.right);

        int oldValue = root.data;

        root.data = leftSum + rightSum;

        return oldValue + root.data;
    }

    // Inorder print (just to verify)
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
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

        transform(root);

        System.out.print("Inorder of Sum Tree: ");
        inorder(root);
    }
}
