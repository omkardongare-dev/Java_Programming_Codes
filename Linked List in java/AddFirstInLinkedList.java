// Add in linked list in first 

import java.util.*;

public class AddFirstInLinkedList {

    // Node class
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    // add at beginning
    public void addFirst(int data) {

        // step 1: create new node
        Node newNode = new Node(data);

        // if list is empty
        if (head == null) {
            head = tail = newNode;
            return;
        }

        // step 2: link new node
        newNode.next = head;

        // step 3: update head
        head = newNode;
    }

    // print linked list
    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        AddFirstInLinkedList ll = new AddFirstInLinkedList(); // class

        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);

        ll.print();
    }
}