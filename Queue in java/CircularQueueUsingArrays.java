// Circular Queue using Arrays

import java.util.*;

public class CircularQueueUsingArrays {
    static int arr[];
    static int size;
    static int front = -1;
    static int rear = -1;

    CircularQueueUsingArrays(int n) {
        arr = new int[n];
        size = n;
    }

    // isEmpty
    public static boolean isEmpty() {
        return front == -1 && rear == -1;
    }

    // isFull
    public static boolean isFull() {
        return (rear + 1) % size == front;
    }

    // add (enqueue)
    public static void add(int data) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }

        // first element
        if (front == -1) {
            front = 0;
        }

        rear = (rear + 1) % size;
        arr[rear] = data;
    }

    // remove (dequeue)
    public static int remove() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        int result = arr[front];

        // last element removal
        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }

        return result;
    }

    // peek
    public static int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front];
    }

    public static void main(String[] args) {
        CircularQueueUsingArrays q = new CircularQueueUsingArrays(5);

        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);

        System.out.println(q.remove()); // 10
        q.add(60);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}