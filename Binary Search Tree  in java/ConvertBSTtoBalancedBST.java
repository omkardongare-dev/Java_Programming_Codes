// Convert BST to Balanced BST in Java

import java.util.*;

public class ConvertBSTtoBalancedBST {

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

    // Store inorder traversal in ArrayList
    public static void getInorder(Node root, ArrayList<Integer> inorder) {
        if (root == null) {
            return;
        }
        getInorder(root.left, inorder);
        inorder.add(root.data);
        getInorder(root.right, inorder);
    }

    // Build balanced BST from sorted inorder list
    public static Node buildBalancedBST(ArrayList<Integer> inorder, int start, int end) {
        if (start > end) {
            return null;
        }

        int mid = (start + end) / 2;
        Node root = new Node(inorder.get(mid));

        root.left = buildBalancedBST(inorder, start, mid - 1);
        root.right = buildBalancedBST(inorder, mid + 1, end);

        return root;
    }

    // Convert BST to Balanced BST
    public static Node convertToBalancedBST(Node root) {
        ArrayList<Integer> inorder = new ArrayList<>();
        getInorder(root, inorder);
        return buildBalancedBST(inorder, 0, inorder.size() - 1);
    }

    // Inorder traversal
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        int values[] = { 1, 2, 3, 4, 5, 6, 7 };
        Node root = null;

        // Create skewed BST
        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]);
        }

        System.out.print("Original BST: ");
        inorder(root);
        System.out.println();

        // Convert to balanced BST
        root = convertToBalancedBST(root);

        System.out.print("Balanced BST: ");
        inorder(root);
    }
}
