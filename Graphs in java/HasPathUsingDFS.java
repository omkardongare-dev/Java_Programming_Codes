// HasPath Using DFS 
// for given src and dest, tell if a path exists from src to dest.

import java.util.ArrayList;

public class HasPathUsingDFS {

    // Edge class
    static class Edge {
        int src;
        int dest;

        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    // Create Graph
    public static void createGraph(ArrayList<Edge>[] graph) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // Undirected graph example
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
    }

    // DFS to check path
    public static boolean hasPathDFS(ArrayList<Edge>[] graph, int curr, int dest, boolean[] visited) {
        if (curr == dest) return true;

        visited[curr] = true;

        for (Edge e : graph[curr]) {
            if (!visited[e.dest]) {
                if (hasPathDFS(graph, e.dest, dest, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);

        boolean[] visited = new boolean[V];

        int src = 0;
        int dest = 4;

        System.out.println("Path from " + src + " to " + dest + ": " +
                hasPathDFS(graph, src, dest, visited));
    }
}