// Merge Sort on a linked list

import java.util.*;

public class MergeSortonLinkedList {

    static class Node {  // O(nlogn)
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public Node head;

    // Add at last
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

    // Print linked list
    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Merge Sort main function
    public Node mergeSort(Node h) {
        // Base case
        if (h == null || h.next == null) return h;

        // Step 1: Split list into halves
        Node middle = getMiddle(h);
        Node nextOfMiddle = middle.next;

        middle.next = null;

        // Step 2: Recursively sort halves
        Node left = mergeSort(h);
        Node right = mergeSort(nextOfMiddle);

        // Step 3: Merge sorted halves
        Node sortedList = sortedMerge(left, right);
        return sortedList;
    }

    // Function to merge two sorted linked lists
    public Node sortedMerge(Node a, Node b) {
        Node result = null;

        if (a == null) return b;
        if (b == null) return a;

        if (a.data <= b.data) {
            result = a;
            result.next = sortedMerge(a.next, b);
        } else {
            result = b;
            result.next = sortedMerge(a, b.next);
        }
        return result;
    }

    // Function to find middle of linked list
    public Node getMiddle(Node h) {
        if (h == null) return h;

        Node slow = h;
        Node fast = h.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        MergeSortonLinkedList ll = new MergeSortonLinkedList();

        ll.addLast(30);
        ll.addLast(10);
        ll.addLast(50);
        ll.addLast(20);
        ll.addLast(40);

        System.out.print("Original List: ");
        ll.print();

        ll.head = ll.mergeSort(ll.head);

        System.out.print("Sorted List: ");
        ll.print();
    }
}