// Lowest Common Ancestor of Binary Tree

import java.util.*;

public class LowestCommonAncestor {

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

    // Find LCA
    public static Node lca(Node root, int n1, int n2) {
        if (root == null) {
            return null;
        }

        // if current node is one of the targets
        if (root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftLCA = lca(root.left, n1, n2);
        Node rightLCA = lca(root.right, n1, n2);

        // if both sides return non-null, root is LCA
        if (leftLCA != null && rightLCA != null) {
            return root;
        }

        // otherwise return non-null side
        return (leftLCA != null) ? leftLCA : rightLCA;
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
        int n2 = 5;

        Node ans = lca(root, n1, n2);

        System.out.println("LCA: " + ans.data);
    }
}
