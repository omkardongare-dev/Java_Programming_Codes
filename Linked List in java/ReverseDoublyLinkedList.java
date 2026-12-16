// reverse a doubly linked list

import java.util.*;

 public class ReverseDoublyLinkedList {

    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node head;
    private Node tail;

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    public void printForward() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Reverse DLL
    public void reverse() {
        Node temp = null;
        Node current = head;

        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;

            current = current.prev; // move to next node (was prev before swap)
        }

        if (temp != null) {
            head = temp.prev; // new head
        }
    }

    public static void main(String[] args) {
        ReverseDoublyLinkedList dll = new ReverseDoublyLinkedList();

        dll.addLast(10);
        dll.addLast(20);
        dll.addLast(30);
        dll.addLast(40);

        System.out.print("Original List: ");
        dll.printForward();

        dll.reverse();

        System.out.print("Reversed List: ");
        dll.printForward();
    }
}