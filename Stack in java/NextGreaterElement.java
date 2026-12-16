// Next Greater Element
// the next greater element of some element x in an array is the first greater element that is to the right of x in the same array.
// arr = [6,8,0,1,3]
// next Greater = [8,-1,1,3,-1]

import java.util.Stack;

public class NextGreaterElement {

    public static void nextGreater(int arr[], int next[]) {
        Stack<Integer> s = new Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {

            // pop smaller elements
            while (!s.isEmpty() && s.peek() <= arr[i]) {
                s.pop();
            }

            // assign next greater
            if (s.isEmpty()) {
                next[i] = -1;
            } else {
                next[i] = s.peek();
            }

            // push current element
            s.push(arr[i]);
        }
    }

    public static void main(String[] args) {   // O(n)
        int arr[] = { 6, 8, 0, 1, 3 };
        int next[] = new int[arr.length];

        nextGreater(arr, next);

        for (int i = 0; i < next.length; i++) {
            System.out.print(next[i] + " ");
        }
    }
}
