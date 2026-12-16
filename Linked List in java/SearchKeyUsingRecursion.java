// Search for a key in a linked list. return the position where it is fount. if not found, return -1.
// using Recursive search

import java.util.*;

public class SearchKeyUsingRecursion {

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

    // recursive search
    public int recursiveSearch(Node head, int key) {

        if (head == null) {
            return -1;
        }

        if (head.data == key) {
            return 0;
        }

        int idx = recursiveSearch(head.next, key);

        if (idx == -1) {
            return -1;
        }

        return idx + 1;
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

        SearchKeyUsingRecursion ll = new SearchKeyUsingRecursion();

        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);
        ll.addLast(40);

        ll.print();

        System.out.println("Key 30 found at index: " + ll.recursiveSearch(head, 30));
        System.out.println("Key 50 found at index: " + ll.recursiveSearch(head, 50));
    }
}