// zig-zag linked list
// for a linked list of the form : L(1)->L(2)->....L(n-1)->L(n) convert it into a zig-zag form i.e : L(1)->L(n)->L(2)->L(n-1)->L(3)->L(n-2)... 

import java.util.*;

public class ZigZagLinkedList {

    static class Node {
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
        while (temp.next != null)
            temp = temp.next;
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

    // Function to reorder list in zig-zag
    public void zigZag() {
        if (head == null || head.next == null)
            return;

        // Step 1: Find middle
        Node slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node firstHalf = head;
        Node secondHalf = slow.next;
        slow.next = null; // split

        // Step 2: Reverse second half
        Node prev = null, curr = secondHalf, next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        secondHalf = prev;

        // Step 3: Merge alternately
        Node temp1, temp2;
        Node p1 = firstHalf, p2 = secondHalf;

        while (p2 != null) {
            temp1 = p1.next;
            temp2 = p2.next;

            p1.next = p2;
            p2.next = temp1;

            p1 = temp1;
            p2 = temp2;
        }

        head = firstHalf;
    }

    public static void main(String[] args) {
        ZigZagLinkedList ll = new ZigZagLinkedList();

        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.addLast(6);

        System.out.print("Original List: ");
        ll.print();

        ll.zigZag();

        System.out.print("Zig-Zag List: ");
        ll.print();
    }
}