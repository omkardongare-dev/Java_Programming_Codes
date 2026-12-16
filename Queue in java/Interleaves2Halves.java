// Interleaves 2 halves of a queue (even length)
// 1 2 3 4 5 6 7 8 9 10

import java.util.*;

public class Interleaves2Halves {

    public static void interleaveQueue(Queue<Integer> q) {

        int n = q.size();
        if (n % 2 != 0) {
            System.out.println("Queue length must be even");
            return;
        }

        Queue<Integer> firstHalf = new LinkedList<>();

        // store first half
        for (int i = 0; i < n / 2; i++) {
            firstHalf.add(q.remove());
        }

        // interleave both halves
        while (!firstHalf.isEmpty()) {
            q.add(firstHalf.remove()); // from first half
            q.add(q.remove());         // from second half
        }
    }

    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 1; i <= 100; i++) {
            q.add(i);
        }

        interleaveQueue(q);

        // print result
        while (!q.isEmpty()) {
            System.out.print(q.remove() + " ");
        }
    }
}