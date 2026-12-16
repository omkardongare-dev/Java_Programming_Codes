// find and remove Nth node from end
// using iterative approach

import java.util.*;

public class RemoveNthNodeFromEnd {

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

    // remove Nth node from end (iterative)
    public void removeNthFromEnd(int n) {

        int size = 0;
        Node temp = head;
        while (temp != null) {
            size++;
            temp = temp.next;
        }

        // if first node to remove
        if (n == size) {
            head = head.next;
            return;
        }

        int i = 1;
        int toFind = size - n;
        Node prev = head;

        while (i < toFind) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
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

        RemoveNthNodeFromEnd ll = new RemoveNthNodeFromEnd();

        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);
        ll.addLast(40);
        ll.addLast(50);

        ll.print();

        ll.removeNthFromEnd(2); // remove 2nd from end

        ll.print();
    }
}