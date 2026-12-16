// Reverse a string using a stack

import java.util.Stack;

public class ReverseStringUsingStack {

    public static String reverseString(String str) {
        Stack<Character> s = new Stack<>();

        // push characters
        for (int i = 0; i < str.length(); i++) {
            s.push(str.charAt(i));
        }

        // pop characters
        StringBuilder result = new StringBuilder();
        while (!s.isEmpty()) {
            result.append(s.pop());
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String str = "Omkar";
        System.out.println(str);
        System.out.println("Reversed String: " + reverseString(str));
    }
}