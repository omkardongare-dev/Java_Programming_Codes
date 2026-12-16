// Reverse a linked list
// using iterative Approach

import java.util.*;

public class ReverseLinkedListUsingIterativeApproach {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    // reverse linked list (iterative)
    public void reverse() {
        Node prev = null;
        Node curr = head;
        Node next;

        tail = head; // important update

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        ReverseLinkedListUsingIterativeApproach ll = new ReverseLinkedListUsingIterativeApproach();

        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);
        ll.addLast(40);

        System.out.print("Original: ");
        ll.print();

        ll.reverse();

        System.out.print("Reversed: ");
        ll.print();
    }
}