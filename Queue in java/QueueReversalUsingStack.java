// Queue Reversal using stack
// 1 2 3 4 5 

import java.util.*;

public class QueueReversalUsingStack {

    public static void reverseQueue(Queue<Integer> q) {

        java.util.Stack<Integer> s = new java.util.Stack<>();

        // Step 1: move queue elements to stack
        while (!q.isEmpty()) {
            s.push(q.remove());
        }

        // Step 2: move stack elements back to queue
        while (!s.isEmpty()) {
            q.add(s.pop());
        }
    }

    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        reverseQueue(q);

        while (!q.isEmpty()) {
            System.out.print(q.remove() + " ");
        }
    }
}