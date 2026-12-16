// Connect N Ropes Problem
// given are N ropes of different lengths, the task is to connect these roaps into one roap with minimum cost.
// such that the cost to connect two ropes in equal to the sum of there length.
// ropes = {4, 3, 2, 6}   ans = 29

import java.util.PriorityQueue;

public class ConnectNropesProblem {

    public static void main(String[] args) {
        int[] ropes = {4, 3, 2, 6};

        // Min Heap
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int r : ropes) {
            pq.add(r);
        }

        int totalCost = 0;

        while (pq.size() > 1) {
            int first = pq.remove();
            int second = pq.remove();

            int sum = first + second;
            totalCost += sum;

            pq.add(sum);
        }

        System.out.println("Minimum Cost = " + totalCost);
    }
}
