// Subtree of Another Tree
// given the roots of two binary trees root and subroot,
// return true if there is a subtree of root with the same structure
// and node values of subroot and false otherwise.

import java.util.*;

public class SubtreeofAnotherTree {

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

    // Check if two trees are identical
    public static boolean isIdentical(Node root, Node subroot) {
        if (root == null && subroot == null) {
            return true;
        }

        if (root == null || subroot == null) {
            return false;
        }

        if (root.data != subroot.data) {
            return false;
        }

        return isIdentical(root.left, subroot.left)
         && isIdentical(root.right, subroot.right);
    }

    // Check if subroot is a subtree of root
    public static boolean isSubtree(Node root, Node subroot) {
        if (root == null) {
            return false;
        }

        if (isIdentical(root, subroot)) {
            return true;
        }

        return isSubtree(root.left, subroot)
                || isSubtree(root.right, subroot);
    }

    public static void main(String[] args) {

        // Main Tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        // Sub Tree
        Node subroot = new Node(2);
        subroot.left = new Node(4);
        subroot.right = new Node(5);

        System.out.println(isSubtree(root, subroot));
    }
}
