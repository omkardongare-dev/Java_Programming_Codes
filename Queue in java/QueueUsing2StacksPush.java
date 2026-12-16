// Queue using 2 Stacks
// using push O(n)

import java.util.*;

public class QueueUsing2StacksPush {

    static java.util.Stack<Integer> s1 = new java.util.Stack<>();
    static java.util.Stack<Integer> s2 = new java.util.Stack<>();

    // isEmpty
    public static boolean isEmpty() {
        return s1.isEmpty();
    }

    // add (enqueue) -> O(n)
    public static void add(int data) {

        // move all elements from s1 to s2
        while (!s1.isEmpty()) {
            s2.push(s1.pop());
        }

        // push new element into s1
        s1.push(data);

        // move everything back to s1
        while (!s2.isEmpty()) {
            s1.push(s2.pop());
        }
    }

    // remove (dequeue) -> O(1)
    public static int remove() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return s1.pop();
    }

    // peek
    public static int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return s1.peek();
    }

    public static void main(String[] args) {

        QueueUsing2StacksPush q = new QueueUsing2StacksPush();

        q.add(10);
        q.add(20);
        q.add(30);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}