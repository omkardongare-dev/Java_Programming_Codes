// remove a loop/cycle in linked list

import java.util.*;

public class RemoveCycleInLinkedList {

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

    // Detect loop
    public boolean hasCycle() {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) return true;
        }
        return false;
    }

    // Remove loop
    public void removeLoop() {
        Node slow = head;
        Node fast = head;

        boolean loopExists = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                loopExists = true;
                break;
            }
        }

        if (!loopExists) return;

        slow = head;
        if (fast == head) {
            while (fast.next != head) {
                fast = fast.next;
            }
            fast.next = null;
            return;
        }

        while (slow.next != fast.next) {
            slow = slow.next;
            fast = fast.next;
        }

        fast.next = null;
    }

    // Safe print (works only if no loop)
    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        RemoveCycleInLinkedList ll = new RemoveCycleInLinkedList();

        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);
        ll.addLast(40);
        ll.addLast(50);

        // create a loop: 50 -> 30
        ll.tail.next = ll.head.next.next;

        System.out.println("Has cycle? " + ll.hasCycle()); // true

        ll.removeLoop();

        System.out.println("Has cycle? " + ll.hasCycle()); // false

        ll.print(); // safe print
    }
}