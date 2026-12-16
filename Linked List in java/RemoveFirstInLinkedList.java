// remove in a linked list using first

import java.util.*;

public class RemoveFirstInLinkedList {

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

    public int removeFirst() {

        if (head == null) {
            System.out.println("Linked List is empty");
            return Integer.MIN_VALUE;
        }

        int val = head.data;
        head = head.next;

        if (head == null) {
            tail = null;
        }

        return val;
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

        RemoveFirstInLinkedList ll = new RemoveFirstInLinkedList();

        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);

        ll.print();

        System.out.println("Removed: " + ll.removeFirst());
        ll.print();
    }
}