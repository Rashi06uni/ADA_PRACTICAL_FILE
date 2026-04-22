
import java.util.*;

public class GraphTraversal{

    static int V = 5;
    static ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

    // ---------- BFS ----------
    static void BFS(int start) {
        boolean visited[] = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        System.out.print("BFS: ");

        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int adj : graph.get(node)) {
                if (!visited[adj]) {
                    visited[adj] = true;
                    q.add(adj);
                }
            }
        }
        System.out.println();
    }

    // ---------- DFS ----------
    static void DFS(int node, boolean visited[]) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int adj : graph.get(node)) {
            if (!visited[adj]) {
                DFS(adj, visited);
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        // Initialize graph
        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        // Add edges
        graph.get(0).add(1);
        graph.get(0).add(2);
        graph.get(1).add(3);
        graph.get(1).add(4);
        graph.get(2).add(4);

        // Run BFS
        BFS(0);

        // Run DFS
        boolean visited[] = new boolean[V];
        System.out.print("DFS: ");
        DFS(0, visited);
    }
}