// Queue using 2 Stacks
// pop operation O(n)

import java.util.*;

public class QueueUsing2StacksPop {

    static java.util.Stack<Integer> s1 = new java.util.Stack<>();
    static java.util.Stack<Integer> s2 = new java.util.Stack<>();

    // isEmpty
    public static boolean isEmpty() {
        return s1.isEmpty();
    }

    // add (enqueue) -> O(1)
    public static void add(int data) {
        s1.push(data);
    }

    // remove (dequeue) -> O(n)
    public static int remove() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        // move all elements except last to s2
        while (s1.size() > 1) {
            s2.push(s1.pop());
        }

        // last element of s1 is front of queue
        int result = s1.pop();

        // move back elements to s1
        while (!s2.isEmpty()) {
            s1.push(s2.pop());
        }

        return result;
    }

    // peek -> O(n)
    public static int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        while (s1.size() > 1) {
            s2.push(s1.pop());
        }

        int front = s1.peek();

        // restore elements
        while (!s2.isEmpty()) {
            s1.push(s2.pop());
        }

        return front;
    }

    public static void main(String[] args) {

        QueueUsing2StacksPop q = new QueueUsing2StacksPop();

        q.add(10);
        q.add(20);
        q.add(30);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}