// Detect a loop/cycle in Linked List
// using (Floyd’s Cycle Detection / Tortoise & Hare)

import java.util.*;

public class FloydsCycleDetection {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public Node head;
    public Node tail;

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    // THIS METHOD MUST BE INSIDE THE CLASS
    public boolean hasCycle() {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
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
        FloydsCycleDetection ll = new FloydsCycleDetection();

        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);
        ll.addLast(40);

        // create a loop
        ll.tail.next = ll.head.next; // 40 -> 20

        System.out.println("Has cycle? " + ll.hasCycle());
    }
}