// linked list java collection framework

import java.util.LinkedList;

public class LinkedListUsingJavaCollectionFramework {
    public static void main(String[] args) {

        // Create a LinkedList of integers
        LinkedList<Integer> ll = new LinkedList<>();

        // Add elements
        ll.add(10); // add at end
        ll.add(20);
        ll.add(30);

        // Add at first
        ll.addFirst(5);

        // Add at last
        ll.addLast(40);

        // Print LinkedList
        System.out.println("LinkedList: " + ll);

        // Get element at index
        System.out.println("Element at index 2: " + ll.get(2));

        // Remove elements
        ll.removeFirst();
        ll.removeLast();
        ll.remove(1); // remove element at index 1

        System.out.println("After removals: " + ll);

        // Check size
        System.out.println("Size: " + ll.size());

        // Check if contains
        System.out.println("Contains 20? " + ll.contains(20));
    }
}