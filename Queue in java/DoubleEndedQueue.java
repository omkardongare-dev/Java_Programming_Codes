// Deque(Double ended queue) in java

import java.util.*;

public class DoubleEndedQueue {
    public static void main(String[] args) {

        Deque<Integer> dq = new LinkedList<>();

        // Add elements at rear
        dq.addLast(10);
        dq.addLast(20);

        // Add elements at front
        dq.addFirst(5);
        dq.addFirst(1);

        System.out.println("Deque: " + dq);

        // Remove elements
        System.out.println("Removed from front: " + dq.removeFirst());
        System.out.println("Removed from rear: " + dq.removeLast());

        // Peek elements
        System.out.println("Front element: " + dq.peekFirst());
        System.out.println("Rear element: " + dq.peekLast());

        System.out.println("Final Deque: " + dq);
    }
}