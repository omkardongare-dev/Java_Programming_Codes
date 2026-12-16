// Bellman–Ford Algorithm 

import java.util.*;

public class BellmanFordAlgorithm {

    // Edge class
    static class Edge {
        int src;
        int dest;
        int wt;

        Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    // Create graph
    public static void createGraph(ArrayList<Edge> graph) {

        graph.add(new Edge(0, 1, 2));
        graph.add(new Edge(0, 2, 4));
        graph.add(new Edge(1, 2, -4));
        graph.add(new Edge(2, 3, 2));
        graph.add(new Edge(3, 4, 4));
        graph.add(new Edge(4, 1, -1));
    }

    // Bellman Ford Algorithm
    public static void bellmanFord(ArrayList<Edge> graph, int V, int src) {

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // Step 1: Relax edges V-1 times
        for (int i = 0; i < V - 1; i++) {
            for (Edge e : graph) {
                if (dist[e.src] != Integer.MAX_VALUE &&
                        dist[e.src] + e.wt < dist[e.dest]) {
                    dist[e.dest] = dist[e.src] + e.wt;
                }
            }
        }

        // Step 2: Check for negative weight cycle
        for (Edge e : graph) {
            if (dist[e.src] != Integer.MAX_VALUE &&
                    dist[e.src] + e.wt < dist[e.dest]) {
                System.out.println("Negative weight cycle exists");
                return;
            }
        }

        // Print distances
        for (int i = 0; i < V; i++) {
            System.out.println("Distance from " + src + " to " + i + " = " + dist[i]);
        }
    }

    public static void main(String[] args) {

        int V = 5;
        ArrayList<Edge> graph = new ArrayList<>();

        createGraph(graph);

        bellmanFord(graph, V, 0);
    }
}