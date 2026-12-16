// Connecting Cities With Minimum Cost
// find the minimum cost for connecting all cities on the map.
// cities[][] = {{0,1,2,3,4}, {1,0,5,0,7}, {2,5,0,6,0}, {3,0,6,0,0}, {4,7,0,0,0}}

import java.util.*;

public class ConnectingCitiesWithMinimumCost {

    static class Pair implements Comparable<Pair> {
        int city;
        int cost;

        Pair(int c, int cost) {
            this.city = c;
            this.cost = cost;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.cost - p2.cost;
        }
    }

    public static int connectCities(int[][] cities) {

        int n = cities.length;
        boolean[] visited = new boolean[n];
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        pq.add(new Pair(0, 0)); // start from city 0
        int totalCost = 0;

        while (!pq.isEmpty()) {
            Pair curr = pq.remove();

            if (!visited[curr.city]) {
                visited[curr.city] = true;
                totalCost += curr.cost;

                for (int i = 0; i < n; i++) {
                    if (cities[curr.city][i] != 0 && !visited[i]) {
                        pq.add(new Pair(i, cities[curr.city][i]));
                    }
                }
            }
        }
        return totalCost;
    }

    public static void main(String[] args) {

        int[][] cities = {
                {0, 1, 2, 3, 4},
                {1, 0, 5, 0, 7},
                {2, 5, 0, 6, 0},
                {3, 0, 6, 0, 0},
                {4, 7, 0, 0, 0}
        };

        System.out.println("Minimum cost to connect all cities = " + connectCities(cities));
    }
}
