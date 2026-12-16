// Queue using Arrays

import java.util.*;

public class QueueUsingArrays {
    static int arr[];
    static int size;
    static int rear;

    // constructor
    QueueUsingArrays(int n) {
        arr = new int[n];
        size = n;
        rear = -1;
    }

    // isEmpty
    public static boolean isEmpty() {
        return rear == -1;
    }

    // add (enqueue)
    public static void add(int data) {
        if (rear == size - 1) {
            System.out.println("Queue is full");
            return;
        }
        rear++;
        arr[rear] = data;
    }

    // remove (dequeue)
    public static int remove() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        int front = arr[0];

        // shift elements
        for (int i = 0; i < rear; i++) {
            arr[i] = arr[i + 1];
        }
        rear--;
        return front;
    }

    // peek
    public static int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[0];
    }

    public static void main(String[] args) {
        QueueUsingArrays q = new QueueUsingArrays(5);

        q.add(10);
        q.add(20);
        q.add(30);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}