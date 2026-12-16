// Diameter of Binary Tree using single recursion (Height + Diameter)

import java.util.*;

public class DiameterofTreeUsingSingleRecursion { // O(n)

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

    static int idx = -1;

    // Build Binary Tree using Preorder
    public static Node buildTree(int nodes[]) {
        idx++;

        if (nodes[idx] == -1) {
            return null;
        }

        Node newNode = new Node(nodes[idx]);
        newNode.left = buildTree(nodes);
        newNode.right = buildTree(nodes);

        return newNode;
    }

    // Pair class to store height & diameter
    static class Info {
        int height;
        int diameter;

        Info(int height, int diameter) {
            this.height = height;
            this.diameter = diameter;
        }
    }

    // Single recursion function
    public static Info diameter(Node root) {
        if (root == null) {
            return new Info(0, 0);
        }

        Info leftInfo = diameter(root.left);
        Info rightInfo = diameter(root.right);

        int height = Math.max(leftInfo.height, rightInfo.height) + 1;

        int dia1 = leftInfo.diameter;
        int dia2 = rightInfo.diameter;
        int dia3 = leftInfo.height + rightInfo.height + 1;

        int diameter = Math.max(dia3, Math.max(dia1, dia2));

        return new Info(height, diameter);
    }

    public static void main(String[] args) {
        int nodes[] = {
            1, 2, 4, -1, -1, 5, -1, -1,
            3, -1, 6, -1, -1
        };

        Node root = buildTree(nodes);

        Info result = diameter(root);

        System.out.println("Height of Tree: " + result.height);
        System.out.println("Diameter of Tree: " + result.diameter);
    }
}
