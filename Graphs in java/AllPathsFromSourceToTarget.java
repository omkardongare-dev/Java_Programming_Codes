// All Paths from Source to Target 

import java.util.ArrayList;

public class AllPathsFromSourceToTarget {

    // Edge class
    static class Edge {
        int src;
        int dest;

        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    // Create Directed Graph
    public static void createGraph(ArrayList<Edge>[] graph) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[1].add(new Edge(1, 3));
        graph[2].add(new Edge(2, 3));
    }

    // DFS to find all paths
    public static void allPaths(ArrayList<Edge>[] graph, int curr,
                                int target, ArrayList<Integer> path) {

        path.add(curr);

        if (curr == target) {
            System.out.println(path);
            path.remove(path.size() - 1);
            return;
        }

        for (Edge e : graph[curr]) {
            allPaths(graph, e.dest, target, path);
        }

        path.remove(path.size() - 1); // backtrack
    }

    public static void main(String[] args) {

        int V = 4;
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);

        int src = 0;
        int target = 3;

        System.out.println("All paths from " + src + " to " + target + ":");
        allPaths(graph, src, target, new ArrayList<>());
    }
}