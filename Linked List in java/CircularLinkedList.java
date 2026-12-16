// Circular linked list 

import java.util.*;

public class CircularLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node tail; // we keep reference to tail for easy insertions

    // Add node at end
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail; // circular
            return;
        }
        newNode.next = tail.next; // new node points to head
        tail.next = newNode;      // old tail points to new node
        tail = newNode;           // update tail
    }

    // Add node at beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;
            return;
        }
        newNode.next = tail.next; // point new node to head
        tail.next = newNode;      // tail points to new node
        // head is tail.next automatically
    }

    // Print list (once)
    public void print() {
        if (tail == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = tail.next; // start from head
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != tail.next);
        System.out.println("(head)");
    }

    // Remove first node
    public void removeFirst() {
        if (tail == null) return; // empty
        if (tail.next == tail) { // only one node
            tail = null;
            return;
        }
        tail.next = tail.next.next; // bypass old head
    }

    // Remove last node
    public void removeLast() {
        if (tail == null) return; // empty
        if (tail.next == tail) { // only one node
            tail = null;
            return;
        }
        Node temp = tail.next; // start from head
        while (temp.next != tail) {
            temp = temp.next;
        }
        temp.next = tail.next; // point to head
        tail = temp;           // update tail
    }

    // Main
    public static void main(String[] args) {
        CircularLinkedList cll = new CircularLinkedList();

        cll.addLast(10);
        cll.addLast(20);
        cll.addLast(30);
        cll.addFirst(5);

        System.out.print("Circular List: ");
        cll.print();

        cll.removeFirst();
        System.out.print("After removing first: ");
        cll.print();

        cll.removeLast();
        System.out.print("After removing last: ");
        cll.print();
    }
}
