// Stack using java collection framework

import java.util.Stack;

public class StackUsingJCF {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        // push elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        // peek top element
        System.out.println("Top element: " + stack.peek());

        // pop element
        System.out.println("Removed: " + stack.pop());

        // check stack
        System.out.println("Stack elements: " + stack);
    }
}