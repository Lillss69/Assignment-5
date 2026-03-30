package Module14;

import java.util.*;

public class Graphs {

    private int V; // number of vertices
    private ArrayList<ArrayList<Integer>> adj;

    // Constructor
    Graphs(int v) {
        V = v;
        adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // Add edge (undirected)
    void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    // 1. Print adjacency list
    void printGraph() {
        for (int i = 0; i < V; i++) {
            System.out.print(i + ": ");
            for (int neighbor : adj.get(i)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }

    // 2. BFS
    void BFS(int start) {
        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        System.out.print("BFS: ");

        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // 3. DFS
    void DFSUtil(int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                DFSUtil(neighbor, visited);
            }
        }
    }

    void DFS(int start) {
        boolean[] visited = new boolean[V];
        System.out.print("DFS: ");
        DFSUtil(start, visited);
        System.out.println();
    }

    // 4. Cycle Detection (DFS - undirected)
    boolean hasCycleUtil(int node, boolean[] visited, int parent) {
        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (hasCycleUtil(neighbor, visited, node))
                    return true;
            } else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }

    boolean hasCycle() {
        boolean[] visited = new boolean[V];

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (hasCycleUtil(i, visited, -1))
                    return true;
            }
        }
        return false;
    }

    // 5. Count Connected Components
    int countComponents() {
        boolean[] visited = new boolean[V];
        int count = 0;

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                DFSUtil(i, visited);
                count++;
            }
        }
        return count;
    }

    // 6. Shortest Path (Unweighted using BFS)
    void shortestPath(int start) {
        int[] dist = new int[V];
        Arrays.fill(dist, -1);

        Queue<Integer> q = new LinkedList<>();
        dist[start] = 0;
        q.add(start);

        while (!q.isEmpty()) {
            int node = q.poll();

            for (int neighbor : adj.get(node)) {
                if (dist[neighbor] == -1) {
                    dist[neighbor] = dist[node] + 1;
                    q.add(neighbor);
                }
            }
        }

        System.out.println("Shortest distances from " + start + ": " + Arrays.toString(dist));
    }

    // 7. Check Bipartite (BFS coloring)
    boolean isBipartite() {
        int[] color = new int[V];
        Arrays.fill(color, -1);

        for (int i = 0; i < V; i++) {
            if (color[i] == -1) {
                Queue<Integer> q = new LinkedList<>();
                q.add(i);
                color[i] = 0;

                while (!q.isEmpty()) {
                    int node = q.poll();

                    for (int neighbor : adj.get(node)) {
                        if (color[neighbor] == -1) {
                            color[neighbor] = 1 - color[node];
                            q.add(neighbor);
                        } else if (color[neighbor] == color[node]) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    // 8. Print neighbors
    void printNeighbors(int node) {
        System.out.print("Neighbors of " + node + ": ");
        for (int neighbor : adj.get(node)) {
            System.out.print(neighbor + " ");
        }
        System.out.println();
    }

    // 9. Count edges and vertices
    void countEdgesVertices() {
        int edges = 0;

        for (int i = 0; i < V; i++) {
            edges += adj.get(i).size();
        }

        edges = edges / 2; // undirected graph

        System.out.println("Vertices: " + V);
        System.out.println("Edges: " + edges);
    }

    // 10. Traverse from a node (BFS used)
    void traverseFromNode(int start) {
        BFS(start);
    }

    // Main method
    public static void main(String[] args) {

        Graphs g = new Graphs(6);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);
        g.addEdge(3, 5);

        System.out.println("Adjacency List:");
        g.printGraph();

        g.BFS(0);
        g.DFS(0);

        System.out.println("Has Cycle: " + g.hasCycle());

        System.out.println("Connected Components: " + g.countComponents());

        g.shortestPath(0);

        System.out.println("Is Bipartite: " + g.isBipartite());

        g.printNeighbors(1);

        g.countEdgesVertices();

        System.out.print("Traversal from node 2: ");
        g.traverseFromNode(2);
    }
}
