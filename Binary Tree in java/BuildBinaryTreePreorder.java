// Build Binary Tree Preorder

import java.util.*;

public class BuildBinaryTreePreorder {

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

    static class BinaryTree {
        static int index = -1;

        // build tree using preorder
        public static Node buildTree(int[] nodes) {
            index++;

            // base case
            if (nodes[index] == -1) {
                return null;
            }

            Node root = new Node(nodes[index]);

            root.left = buildTree(nodes);
            root.right = buildTree(nodes);

            return root;
        }
    }

    public static void main(String[] args) {
        int[] nodes = {
            1, 2, 4, -1, -1, 5, -1, -1,
            3, -1, 6, -1, -1
        };

        Node root = BinaryTree.buildTree(nodes);

        System.out.println("Binary Tree built successfully");
    }
}
