// Cheapest Flights Within K Stops
// there are n cities connected by some number of flights. 
// you are given an array flights where flights[i] = [from, to, price] indicates that there is a flights,
// you are also given therr interger src, dst, and k, return the cheapest price from src to dst with at most k stops.
// if there is no such route, return -1.
// flights = [[0,1,100],[1,2,100],[0,2,500]]
// src = 0, dst = 2, k = 1

import java.util.*;

public class CheapestFlightsWithinKstops {

    static class Edge {
        int dest;
        int cost;

        Edge(int d, int c) {
            dest = d;
            cost = c;
        }
    }

    static class Info {
        int node;
        int cost;
        int stops;

        Info(int n, int c, int s) {
            node = n;
            cost = c;
            stops = s;
        }
    }

    public static int cheapestFlight(int n, int[][] flights, int src, int dst, int k) {

        // Create graph
        ArrayList<Edge>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] f : flights) {
            graph[f[0]].add(new Edge(f[1], f[2]));
        }

        // Distance array
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        Queue<Info> q = new LinkedList<>();
        q.add(new Info(src, 0, 0));

        while (!q.isEmpty()) {
            Info curr = q.remove();

            if (curr.stops > k) break;

            for (Edge e : graph[curr.node]) {
                int newCost = curr.cost + e.cost;

                if (newCost < dist[e.dest]) {
                    dist[e.dest] = newCost;
                    q.add(new Info(e.dest, newCost, curr.stops + 1));
                }
            }
        }

        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }

    public static void main(String[] args) {

        int[][] flights = {
                {0, 1, 100},
                {1, 2, 100},
                {0, 2, 500}
        };

        int n = 3;
        int src = 0;
        int dst = 2;
        int k = 1;

        System.out.println(cheapestFlight(n, flights, src, dst, k));
    }
}
