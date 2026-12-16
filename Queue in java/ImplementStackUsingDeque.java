// Implement Stack using Deque

import java.util.*;

public class ImplementStackUsingDeque {

    static class StackUsingDeque {
        Deque<Integer> dq = new LinkedList<>();

        // Push element
        public void push(int data) {
            dq.addFirst(data); // LIFO
        }

        // Pop element
        public int pop() {
            if (dq.isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            return dq.removeFirst();
        }

        // Peek element
        public int peek() {
            if (dq.isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            return dq.peekFirst();
        }

        // Check if empty
        public boolean isEmpty() {
            return dq.isEmpty();
        }
    }

    public static void main(String[] args) {

        StackUsingDeque stack = new StackUsingDeque();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.peek());

        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
    }
}
