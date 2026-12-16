// Implement Queue using Deque

import java.util.*;

public class ImplementQueueUsingDeque {

    static class QueueUsingDeque {
        Deque<Integer> dq = new LinkedList<>();

        // Enqueue
        public void add(int data) {
            dq.addLast(data); // insert at rear
        }

        // Dequeue
        public int remove() {
            if (dq.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return dq.removeFirst(); // remove from front
        }

        // Peek
        public int peek() {
            if (dq.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return dq.peekFirst(); // front element
        }

        // isEmpty
        public boolean isEmpty() {
            return dq.isEmpty();
        }
    }

    public static void main(String[] args) {

        QueueUsingDeque queue = new QueueUsingDeque();

        queue.add(10);
        queue.add(20);
        queue.add(30);

        System.out.println("Front element: " + queue.peek());

        while (!queue.isEmpty()) {
            System.out.println(queue.remove());
        }
    }
}

