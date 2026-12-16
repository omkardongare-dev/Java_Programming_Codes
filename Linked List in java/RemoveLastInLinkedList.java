// remove in a linked list using last

import java.util.*;

public class RemoveLastInLinkedList {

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

    public int removeLast() {

        if (head == null) {
            System.out.println("Linked List is empty");
            return Integer.MIN_VALUE;
        }

        if (head == tail) {
            int val = head.data;
            head = tail = null;
            return val;
        }

        Node temp = head;
        while (temp.next != tail) {
            temp = temp.next;
        }

        int val = tail.data;
        temp.next = null;
        tail = temp;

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

        RemoveLastInLinkedList ll = new RemoveLastInLinkedList();

        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);

        ll.print();

        System.out.println("Removed: " + ll.removeLast());
        ll.print();
    }
}