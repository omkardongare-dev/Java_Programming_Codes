// Duplicate Parentheses
// Given a balanced expression, find whether it contains duplicate parentheses or not.
// A set of parentheses is said to be duplicate if the same subexpression is surrounded by multiple parentheses.
// Return true if the expression contains duplicate parentheses, otherwise return false.
// Example-  Input:  (((a+(b)))+(c+d))   Output: true

import java.util.Stack;

public class DuplicateParenthesesProblem {

    public static boolean isDuplicate(String str) {
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // closing bracket
            if (ch == ')') {
                int count = 0;

                while (s.peek() != '(') {
                    s.pop();
                    count++;
                }

                // pop opening bracket
                s.pop();

                // duplicate found
                if (count <= 1) {
                    return true;
                }
            }
            // opening bracket or character
            else {
                s.push(ch);
            }
        }
        return false;
    }

    public static void main(String[] args) { // O(n)
        String expr1 = "(((a+(b)))+(c+d))";
        String expr2 = "(a-b)";

        System.out.println(isDuplicate(expr1)); // true
        System.out.println(isDuplicate(expr2)); // false
    }
}