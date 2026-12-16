// Queue using java collection framework

import java.util.*;

public class QueueUsingJCF {

    public static void main(String[] args) {  // O(n)

        Queue<Integer> q = new LinkedList<>();

        // add (enqueue)
        q.add(10);
        q.add(20);
        q.add(30);

        // peek
        System.out.println("Front element: " + q.peek());

        // remove (dequeue)
        while (!q.isEmpty()) {
            System.out.println(q.remove());
        }
    }
}